package com.mycompany.gymapp;

import java.util.Scanner;
import java.util.ArrayList;


public class GymManager {
    
 private ArrayList<GymMember> members = new ArrayList<>();
private Scanner input = new Scanner(System.in);

public void addMember() {
    System.out.print("Enter Member ID: ");
    String id = input.nextLine();
    System.out.print("Enter Name: ");
    String name = input.nextLine();
    System.out.print("Enter Age: ");
    int age = Integer.parseInt(input.nextLine());
    members.add(new GymMember(id, name, age));
    System.out.println("Member added successfully.");
}

public GymMember searchMember(String id) {
    for (GymMember member : members) {
        if (member.getMemberId().equals(id)) {
            return member;
        }
    }
    return null;
}

public void updateMember() {
    System.out.print("Enter Member ID to update: ");
    String id = input.nextLine();
    GymMember member = searchMember(id);
    if (member != null) {
        System.out.print("Enter new name: ");
        member.setName(input.nextLine()); 
        System.out.print("Enter new age: ");
        member.setAge(Integer.parseInt(input.nextLine())); 
        System.out.println("Member updated successfully.");
    } else {
        System.out.println("Member not found.");
    }
}


    public void deleteMember() {
        System.out.print("Enter Member ID to delete: ");
        String id = input.nextLine();
        GymMember member = searchMember(id);
        if (member != null) {
            members.remove(member);
            System.out.println("Member deleted successfully.");
        } else {
            System.out.println("Member not found.");
        }
    }

    public void generateReport() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
        } else {
            System.out.println("\n--- Members Report ---");
            for (GymMember member : members) {
                System.out.println(member);
            }
        }
    }
}
