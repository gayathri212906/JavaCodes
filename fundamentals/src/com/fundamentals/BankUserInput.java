package com.fundamentals;

import java.util.Scanner;

public class BankUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- BANK ACCOUNT DETAILS -----");

        System.out.print("Enter User Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accNo = sc.nextLong();

        System.out.print("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        System.out.println("\n--- User Details ---");
        System.out.println("Name: " + name);
        System.out.println("Account Number: " + accNo);
        System.out.println("Balance: ₹" + balance);

        System.out.print("\nEnter Deposit Amount: ");
        double deposit = sc.nextDouble();
        balance = balance + deposit;

        System.out.print("Enter Withdraw Amount: ");
        double withdraw = sc.nextDouble();

        if (withdraw <= balance) {
            balance = balance - withdraw;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }

        System.out.println("\nFinal Balance: ₹" + balance);

        sc.close();
    }
}