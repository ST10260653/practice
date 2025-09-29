/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.st10260653_practice;

import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */
public class RunApplication{
    
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

        // User input
        System.out.print("Enter the accident vehicle type: ");
        String vehicleType = scanner.nextLine();

        System.out.print("Enter the city for the vehicle accidents: ");
        String city = scanner.nextLine();

        System.out.print("Enter the total " + vehicleType + " accidents for " + city + ": ");
        int total = scanner.nextInt();

        // Instantiate report object
        RoadAccidentReport report = new RoadAccidentReport(vehicleType, city, total);

        // Print the report
        report.printAccidentReport();

        scanner.close();
    }
    
}


