package com.fundamentals;

public class PencilPurchase {
    public static void main(String[] args) {

        int totalMoney = 100;
        int pencilCost = 7;

        int pencilsBought = totalMoney / pencilCost;
        int remainingAmount = totalMoney % pencilCost;

        System.out.println("Pencils bought: " + pencilsBought);
        System.out.println("Remaining amount: Rs " + remainingAmount);
    }
}
