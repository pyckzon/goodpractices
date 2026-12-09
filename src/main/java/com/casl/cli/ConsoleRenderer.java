package com.casl.cli;

import com.casl.catalog.Perspective;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ConsoleRenderer {
    private static final String RESET = "\u001B[0m";
    private static final String BOLD = "\u001B[1m";
    private static final String CYAN = "\u001B[36m";
    private static final String BLUE = "\u001B[34m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final Pattern VARIANT_CLASS = Pattern.compile("\\bclass\\s+(Junior|Senior|CommonMistake)\\b");
    private static final Pattern ERROR_COMMENT = Pattern.compile(
            "(?iu)\\b(error(?:es)?|incorrect[oa]s?|equivocad[oa]s?|problema|obsolet[oa]s?|"
                    + "desactualizad[oa]s?|no\\s+(?:cumple|cruza|consulta)|rompe|falla|fallo)\\b"
    );

    private final boolean enabled;

    ConsoleRenderer(boolean enabled) {
        this.enabled = enabled;
    }

    public static boolean colorsEnabledFromEnvironment() {
        String override = System.getProperty("goodpractices.cli.color");
        if (override != null) {
            return Boolean.parseBoolean(override);
        }
        return System.getenv("NO_COLOR") == null && !"dumb".equalsIgnoreCase(System.getenv("TERM"));
    }

    String heading(String text) {
        return style(text, BOLD, CYAN);
    }

    String variantHeading(String text, Perspective perspective) {
        return style(text, BOLD, perspectiveColor(perspective));
    }

    String markdown(String markdown) {
        Objects.requireNonNull(markdown, "markdown");
        if (!enabled) {
            return markdown;
        }

        String[] lines = markdown.split("\\R", -1);
        for (int i = 0; i < lines.length; i++) {
            String trimmed = lines[i].stripLeading();
            int level = headingLevel(trimmed);
            if (level > 0) {
                String color = switch (level) {
                    case 1 -> CYAN;
                    case 2 -> BLUE;
                    default -> YELLOW;
                };
                lines[i] = style(lines[i], BOLD, color);
            }
        }
        return String.join("\n", lines);
    }

    String source(String source, Perspective selectedPerspective) {
        Objects.requireNonNull(source, "source");
        Objects.requireNonNull(selectedPerspective, "selectedPerspective");
        if (!enabled) {
            return source;
        }

        String[] lines = source.split("\\R", -1);
        StringBuilder rendered = new StringBuilder(source.length() + lines.length * 16);
        Perspective currentPerspective = selectedPerspective;
        boolean inBlockComment = false;
        boolean inTextBlock = false;
        for (int i = 0; i < lines.length; i++) {
            String line = lines[i];
            Matcher variantClass = VARIANT_CLASS.matcher(line);
            if (variantClass.find()) {
                currentPerspective = perspectiveForClass(variantClass.group(1));
            }

            LineComments comments = findComments(line, inBlockComment, inTextBlock);
            inBlockComment = comments.inBlockComment();
            inTextBlock = comments.inTextBlock();
            appendColoredLine(rendered, line, comments.spans(), currentPerspective);
            if (i < lines.length - 1) {
                rendered.append('\n');
            }
        }
        return rendered.toString();
    }

    private void appendColoredLine(StringBuilder target, String line, List<CommentSpan> comments,
                                   Perspective perspective) {
        String codeColor = perspectiveColor(perspective);
        int cursor = 0;
        for (CommentSpan comment : comments) {
            appendStyled(target, line.substring(cursor, comment.start()), codeColor);
            String commentText = line.substring(comment.start(), comment.end());
            String commentColor = perspective == Perspective.COMMON_MISTAKE
                    || ERROR_COMMENT.matcher(commentText).find() ? RED : GREEN;
            appendStyled(target, commentText, commentColor);
            cursor = comment.end();
        }
        appendStyled(target, line.substring(cursor), codeColor);
    }

    private LineComments findComments(String line, boolean inBlockComment, boolean inTextBlock) {
        List<CommentSpan> spans = new ArrayList<>();
        int index = 0;
        while (index < line.length()) {
            if (inBlockComment) {
                int end = line.indexOf("*/", index);
                if (end < 0) {
                    spans.add(new CommentSpan(index, line.length()));
                    return new LineComments(spans, true, inTextBlock);
                }
                spans.add(new CommentSpan(index, end + 2));
                index = end + 2;
                inBlockComment = false;
                continue;
            }
            if (inTextBlock) {
                int end = findTextBlockEnd(line, index);
                if (end < 0) {
                    return new LineComments(spans, false, true);
                }
                index = end + 3;
                inTextBlock = false;
                continue;
            }
            if (line.startsWith("\"\"\"", index)) {
                index += 3;
                inTextBlock = true;
                continue;
            }

            char current = line.charAt(index);
            if (current == '"' || current == '\'') {
                index = skipQuotedText(line, index, current);
            } else if (current == '/' && index + 1 < line.length() && line.charAt(index + 1) == '/') {
                spans.add(new CommentSpan(index, line.length()));
                break;
            } else if (current == '/' && index + 1 < line.length() && line.charAt(index + 1) == '*') {
                int end = line.indexOf("*/", index + 2);
                if (end < 0) {
                    spans.add(new CommentSpan(index, line.length()));
                    inBlockComment = true;
                    break;
                }
                spans.add(new CommentSpan(index, end + 2));
                index = end + 2;
            } else {
                index++;
            }
        }
        return new LineComments(spans, inBlockComment, inTextBlock);
    }

    private int findTextBlockEnd(String line, int fromIndex) {
        int end = line.indexOf("\"\"\"", fromIndex);
        while (end >= 0) {
            int precedingBackslashes = 0;
            for (int i = end - 1; i >= 0 && line.charAt(i) == '\\'; i--) {
                precedingBackslashes++;
            }
            if (precedingBackslashes % 2 == 0) {
                return end;
            }
            end = line.indexOf("\"\"\"", end + 3);
        }
        return -1;
    }

    private int skipQuotedText(String line, int openingQuote, char quote) {
        int index = openingQuote + 1;
        while (index < line.length()) {
            char current = line.charAt(index);
            if (current == '\\') {
                index += 2;
            } else if (current == quote) {
                return index + 1;
            } else {
                index++;
            }
        }
        return line.length();
    }

    private int headingLevel(String line) {
        int level = 0;
        while (level < line.length() && line.charAt(level) == '#') {
            level++;
        }
        return level > 0 && level <= 6 && level < line.length() && Character.isWhitespace(line.charAt(level))
                ? level : 0;
    }

    private Perspective perspectiveForClass(String className) {
        return switch (className) {
            case "Junior" -> Perspective.JR;
            case "Senior" -> Perspective.SENIOR;
            case "CommonMistake" -> Perspective.COMMON_MISTAKE;
            default -> throw new IllegalArgumentException("Variante Java desconocida: " + className);
        };
    }

    private String perspectiveColor(Perspective perspective) {
        return switch (perspective) {
            case JR -> CYAN;
            case SENIOR -> BLUE;
            case COMMON_MISTAKE -> YELLOW;
        };
    }

    private String style(String text, String... styles) {
        if (!enabled || text.isEmpty()) {
            return text;
        }
        return String.join("", styles) + text + RESET;
    }

    private void appendStyled(StringBuilder target, String text, String color) {
        if (text.isEmpty()) {
            return;
        }
        target.append(color).append(text).append(RESET);
    }

    private record CommentSpan(int start, int end) {
    }

    private record LineComments(List<CommentSpan> spans, boolean inBlockComment, boolean inTextBlock) {
    }
}