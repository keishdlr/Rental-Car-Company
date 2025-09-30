package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {

    public static void main(String[] args) {

        Scanner RCC = new Scanner(System.in);
        double basePrice = 29.99;
        // Ask for pick-up date and store in variable pickUp
        System.out.println("State your pick up date");
        String pickUp = RCC.nextLine();
        System.out.println("How many days would you like to rent for?");
        int numDays = RCC.nextInt();
        System.out.println(" Days = " + numDays + " Start date " + pickUp);

        double total = 0;
        double subtotal = options(total);
        System.out.println("Your subtotal for " + numDays + "days is $ " + subtotal);

        System.out.println("What is your age?");
        Scanner howOld = new Scanner(System.in);
        int age = howOld.nextInt();
        if (age < 25) {
            total = (subtotal * 0.30) * 100;
            System.out.println(" Your total is " + total);
        }
        else {
            System.out.println(" Your total is " + subtotal);
        }

        System.out.println("Base price $ ");
        System.out.println("Option COst $ " + subtotal);
        System.out.println(" Total cost $ " + total);

    }
public static double options (double total){
             total = 0;
    System.out.println(" Would you like an electronic toll car? ");
    Scanner theScanner = new Scanner(System.in);
    String tollTag = theScanner.nextLine();
    if (tollTag.equals("yes")) {
        total += 3.95;
    }
    System.out.println(" Would you like a GPS? ");
    String gps = theScanner.nextLine();
    if (gps.equals("yes")) {
        total += 2.95;
    }

    System.out.println(" Would you like roadside assistance? ");
    String RA = theScanner.nextLine();
    if (RA.equals("yes")) {
        total += 3.95;
    }
        return total;
}
}
