package com.casl.examples.oop;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class EncapsulationDemos {
    private EncapsulationDemos() {
    }

    public static final class Junior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Account {
                private int balance;

                void deposit(int amount) {
                    if (amount > 0) {
                        balance += amount;
                    }
                }

                int balance() {
                    return balance;
                }
            }
            Account account = new Account();
            account.deposit(25);
            output.println("Saldo protegido por operaciones: " + account.balance());
        }
    }

    public static final class Senior implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Account {
                private int balance;

                void deposit(int amount) {
                    if (amount <= 0) {
                        throw new IllegalArgumentException("El depósito debe ser positivo");
                    }
                    balance = Math.addExact(balance, amount);
                }

                int balance() {
                    return balance;
                }
            }
            Account account = new Account();
            account.deposit(25);
            output.println("Saldo con invariante validada: " + account.balance());
        }
    }

    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Account {
                int balance;
            }
            Account account = new Account();
            account.balance = -25;
            output.println("Error: el estado público permite un saldo inválido = " + account.balance);
        }
    }
}