/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.gymapp;

public class GymMember_1{
    private String memberId;
    private String name;
    private int age;
    private String planType;
    private String paymentStatus;

    public GymMember_1(String memberId, String name, int age, String planType, String paymentStatus) {
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.planType = planType;
        this.paymentStatus = paymentStatus;
    }

    public String getMemberId() { return memberId; }
    public void setMemberId(String memberId) { this.memberId = memberId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getPlanType() { return planType; }
    public void setPlanType(String planType) { this.planType = planType; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    @Override
    public String toString() {
        return "Member ID: " + memberId +
               ", Name: " + name +
               ", Age: " + age +
               ", Plan: " + planType +
               ", Payment: " + paymentStatus;
    }
}
