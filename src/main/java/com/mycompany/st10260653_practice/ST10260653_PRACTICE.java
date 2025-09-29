/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.st10260653_practice;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class ST10260653_PRACTICE {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1D Array for cities
        String[] cities = {"Cape Town", "Johannesburg", "Port Elizabeth"};

        // 2D Array: [city][0=Cars, 1=Bikes]
        int[][] accidents = new int[cities.length][2];

        System.out.println("=== ROAD ACCIDENT RECORDING SYSTEM ===");

        // Populate accidents data from user input
        for (int i = 0; i < cities.length; i++) {
            System.out.print("Enter the number of car accidents for " + cities[i] + ": ");
            accidents[i][0] = scanner.nextInt();

            System.out.print("Enter the number of motor bike accidents for " + cities[i] + ": ");
            accidents[i][1] = scanner.nextInt();
        }

        // Print Report Header
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("ROAD ACCIDENT REPORT");
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-25s %-25s%n", "", "CAR", "MOTOR BIKE");

        // Variables to track city with most accidents
        int highestTotal = 0;
        String highestCity = "";

        // Print accidents for each city
        for (int i = 0; i < cities.length; i++) {
            System.out.printf("%-20s %-25d %-25d%n",
                    cities[i], accidents[i][0], accidents[i][1]);
        }

        System.out.println("------------------------------------------------------------------------------------------");
        System.out.println("ROAD ACCIDENT TOTALS FOR EACH CITY");
        System.out.println("------------------------------------------------------------------------------------------");

        // Calculate totals per city & find highest
        for (int i = 0; i < cities.length; i++) {
            int total = accidents[i][0] + accidents[i][1];
            System.out.printf("%-20s %d%n", cities[i], total);

            if (total > highestTotal) {
                highestTotal = total;
                highestCity = cities[i];
            }
        }

        // Display city with the most accidents
        System.out.println();
        System.out.println("CITY WITH THE MOST VEHICLE ACCIDENTS: " + highestCity);
        System.out.println("------------------------------------------------------------------------------------------");

        scanner.close();
    }
}
