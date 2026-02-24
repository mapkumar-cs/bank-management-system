package src_lab4;

import java.util.Scanner;

public class BankManagementSystem {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String name = "";
        double balance = 0;
        int choice;

        System.out.println("Welcome to Bank Management System");

        System.out.print("Enter your name: ");
        name = input.nextLine();

        System.out.print("Enter starting balance: ");
        balance = input.nextDouble();

        do {

            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            choice = input.nextInt();

            if(choice == 1) {

                System.out.print("Enter deposit amount: ");
                double deposit = input.nextDouble();
                balance = balance + deposit;

                System.out.println("Deposit successful");

            }

            else if(choice == 2) {

                System.out.print("Enter withdraw amount: ");
                double withdraw = input.nextDouble();

                if(withdraw > balance) {

                    System.out.println("Insufficient balance");

                } else {

                    balance = balance - withdraw;
                    System.out.println("Withdraw successful");

                }

            }

            else if(choice == 3) {

                System.out.println("Account Name: " + name);
                System.out.println("Balance: " + balance);

            }

        } while(choice != 4);

        System.out.println("Thank you for using bank system");

    }
}