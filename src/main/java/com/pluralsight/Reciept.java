package com.pluralsight;

public class Reciept {

    public static void main(String[] args) {

        double price = 4.00;
        int quantity = 20;

        String item = "apples";

        price = quantity * price;


        System.out.println("You bought 20" + " " + item + " " + " for" + " " + price);

    }
}
