/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gymapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */

import java.util.Scanner;

public class GymApp {
    public static void main(String[] args) {
        GymManager manager = new GymManager();
        Scanner input = new Scanner(System.in);
        int choice = 0;

        do {
            System.out.println(" *****ZONE FITNESS CLUB****");
            System.out.println("1. Register New Member");
            System.out.println("2. Search Member");
            System.out.println("3. Update Member");
            System.out.println("4. Delete Member");
            System.out.println("5. View Members Report");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            if (input.hasNextInt()) {
                choice = input.nextInt();
                input.nextLine();
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    manager.addMember();
                    break;
                case 2:
                    System.out.print("Enter Member ID to search: ");
                    String id = input.nextLine();
                    GymMember found = manager.searchMember(id);
                    if (found != null) {
                        System.out.println("Member found: " + found);
                    } else {
                        System.out.println("Member not found.");
                    }
                    break;
                case 3:
                    manager.updateMember();
                    break;
                case 4:
                    manager.deleteMember();
                    break;
                case 5:
                    manager.generateReport();
                    break;
                case 6:
                    System.out.println("Exiting application...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        input.close();
    }
}
       