package com.casl.examples.oop;

import com.casl.catalog.ExampleDemo;

import java.io.PrintStream;

public final class EncapsulationDemos {
    private EncapsulationDemos() {
    }

    // Jr: mantiene privado el saldo y acepta depósitos positivos mediante una operación.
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

    // Senior hace explícita la regla inválida y también detecta desbordamientos al sumar.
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

    // Error común: el campo público permite que cualquier código salte las reglas de la cuenta.
    public static final class CommonMistake implements ExampleDemo {
        @Override
        public void run(PrintStream output) {
            class Account {
                int balance; // Línea del error: cualquier consumidor puede asignar aquí un saldo inválido.
            }
            Account account = new Account();
            account.balance = -25;
            output.println("Error: el estado público permite un saldo inválido = " + account.balance);
        }
    }
}