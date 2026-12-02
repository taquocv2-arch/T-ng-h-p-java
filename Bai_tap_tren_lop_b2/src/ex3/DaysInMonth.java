/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex3;

import java.util.Scanner;

public class DaysInMonth {
    private int month;
    private int year;

    public DaysInMonth() {
        this.month = 1;
        this.year = 2026;
    }

    public DaysInMonth(int month, int year) {
        this.month = month;
        this.year = year;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // Helper method to check leap year
    // Phuong thuc phu kiem tra nam nhuan
    public boolean isLeapYear() {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Calculate and print the number of days
    // Tinh va in ra so ngay
    public void displayDays() {
        int days;
        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            case 2:
                days = isLeapYear() ? 29 : 28;
                break;
            default:
                System.out.println("Invalid month. Please enter a value between 1 and 12.");
                return;
        }

        System.out.printf("Month %d of year %d has %d days.%n", month, year, days);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        DaysInMonth calculator = new DaysInMonth(month, year);
        calculator.displayDays();

        sc.close();
    }
}