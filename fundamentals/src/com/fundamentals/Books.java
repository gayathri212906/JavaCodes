package com.fundamentals;
  public class Books {

    int bookId;
    String title;
    String author;
    int price;

    // Method to calculate discounted price (10% discount)
    double discountPrice() {
        return price - (price * 0.10);
    }

    // Method to print book details
    void printStatements() {
        System.out.println("Book Id: " + bookId);
        System.out.println("Book Title: " + title);
        System.out.println("Book Author: " + author);
        System.out.println("Selling Price: " + price);
        System.out.println("Discounted Price: " + discountPrice());
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {

        Books a1 = new Books();
        a1.bookId = 10;
        a1.title = "Pride and Prejudice";
        a1.author = "Jane Austen";
        a1.price = 500;

        Books a2 = new Books();
        a2.bookId = 11;
        a2.title = "The Alchemist";
        a2.author = "Paulo Coelho";
        a2.price = 600;

        a1.printStatements();
        a2.printStatements();
    }
}