package com.pluralsight;

import java.util.Scanner;

public class App 
{
    public static void main(String[] args)
    {
        Double dailyRentalRate = 29.99;
        Double basicCarRental = 0.0;
        Double optionsCost = 0.0;
        Double underageSurcharge = 0.0;
        Double totalCost = 0.0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter pickup date: ");
        String pickupDate = scanner.nextLine();

        System.out.print("Enter number of days for the rental: ");
        int numberOfDays = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Do you want an electronic toll tag at $3.95/day (y/n)? ");
        String option = scanner.nextLine();
        if (option.equalsIgnoreCase("y")) {
            optionsCost += 3.95 * numberOfDays;
        }

        System.out.print("Do you want a GPS at $2.95/day (y/n)? ");
        option = scanner.nextLine();
        if (option.equalsIgnoreCase("y")) {
            optionsCost += 2.95 * numberOfDays;
        }

        System.out.print("Do you want roadside assistance at $3.95/day (y/n)? ");
        option = scanner.nextLine();
        if (option.equalsIgnoreCase("y")) {
            optionsCost += 3.95 * numberOfDays;
        }

        System.out.print("How old are you? ");
        int age = scanner.nextInt();



        basicCarRental = dailyRentalRate * numberOfDays;
        if (age < 25) {
            underageSurcharge = basicCarRental * 0.3;
        }
        totalCost = basicCarRental + optionsCost - underageSurcharge;

        System.out.printf("Pickup date: $s\n" + pickupDate);
        System.out.printf("Basic car rental cost: $%.2f\n", basicCarRental);
        System.out.printf("Options cost: +$%.2f\n", optionsCost);
        System.out.printf("Underage surcharge: -$%.2f\n", underageSurcharge);
        System.out.printf("Total cost: $%.2f\n", totalCost);

        scanner.close();
    }
}
