package com.fundamentals;

import java.util.Scanner;

public class BankMultipleUser {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of users: ");
        int users = sc.nextInt();

        for (int i = 1; i <= users; i++) {

            System.out.println("\n----- BANK ACCOUNT DETAILS : USER " + i + " -----");

            System.out.print("Enter User Name: ");
            sc.nextLine(); // consume leftover newline
            String name = sc.nextLine();

            System.out.print("Enter Account Number: ");
            long accNo = sc.nextLong();

            System.out.print("Enter Initial Balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter Deposit Amount: ");
            double deposit = sc.nextDouble();
            balance += deposit;

            System.out.print("Enter Withdraw Amount: ");
            double withdraw = sc.nextDouble();

            if (withdraw <= balance) {
                balance -= withdraw;
                System.out.println("Withdrawal Successful");
            } else {
                System.out.println("Insufficient Balance");
            }

            System.out.println("\n--- Final Details ---");
            System.out.println("Name: " + name);
            System.out.println("Account Number: " + accNo);
            System.out.println("Final Balance: ₹" + balance);
        }

        sc.close();
    }
}
