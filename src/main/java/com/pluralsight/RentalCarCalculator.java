package com.pluralsight;

import java.util.Scanner;

public class RentalCarCalculator {

    public static void main(String[] args) {

        Scanner RCC = new Scanner(System.in);

        // Ask for pick-up date and store in variable pickUp
        System.out.println("State your pick up date");
        String pickUp = "";
        System.out.println("How many days would you like the rental for");
        int numDays = 0;
        // Restart loop if not correct
        System.out.println(" Days = " + numDays + " Start date " +pickUp);

        // Try again or continue with the program
       // System.out.println(" Do you want to continue? (yes/no): ");
      //  String userInput = RCC.nextLine();
     //   if (userInput.equalsIgnoreCase("no")) {
           //restart at the top
           // else continue program "do nothing
      //  }
        double subtotal = options(double total);
        System.out.println("Your subtotal for " + numDays + "days is $ " + subtotal);

        System.out.println("What is your age?");
        Scanner howOld = new Scanner.nextint();
        int age = howOld.nextInt();
        if (age < 25) {
            total = (total * 0.30) * 100;
            System.out.println(" Your total is " + total);
        }
        else {
            System.out.println(" Your total is " + subtotal);
        }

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
