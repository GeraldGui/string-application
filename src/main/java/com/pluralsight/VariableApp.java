package com.pluralsight;

public class VariableApp {

    public static void main(String[] args) {

        // Variables for Step 1 and Step 2
        double coffee = 4.99;
        int classYear = 2027;
        int daysInWeek = 7;

        boolean pets = false;
        boolean raining = false;

        String favColor = "Green";
        String message = "I do not like green eggs and ham. I do not like them, Sam-I-Am";
        char middleInitial = 'D';
        char favLetter = 'A';

        // Using favColor and Message
        System.out.println("My favorite color is" + " " + favColor + " " + "and" + " " + message + ".");

        // Using daysInWeek and classYear
        System.out.println("It's the" + " " + daysInWeek + " " + "month of" + " " + classYear + ".");

        // Using coffee
        System.out.println("My coffee is" + " " + coffee + " " + "today!");

        // Using favLetter, middleInitial, and pets
        System.out.println("They said pets with the letter" + " " + favLetter + " " + "end with the letter" + " " + middleInitial + " " + "but it's not true it's" + " " + pets + "!");

        // Using raining
        System.out.println("The news said it is true its going to rain but it's" + " " + raining + "!");


    }
}
