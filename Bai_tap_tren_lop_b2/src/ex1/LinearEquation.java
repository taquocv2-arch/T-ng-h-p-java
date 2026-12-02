/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex1;

import java.util.Scanner;

public class LinearEquation {
    private double a;
    private double b;

    public LinearEquation() {
        this.a = 0.0;
        this.b = 0.0;
    }

    public LinearEquation(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public void setA(double a) {
        this.a = a;
    }

    public double getB() {
        return b;
    }

    public void setB(double b) {
        this.b = b;
    }

    // Business logic method to solve the equation
    // Phuong thuc xu ly nghiep vu giai phuong trinh
    public void solve() {
        if (a == 0) {
            if (b == 0) {
                System.out.println("Infinitely many solutions.");
            } else {
                System.out.println("No solution.");
            }
        } else {
            double x = -b / a;
            System.out.printf("Solution: x = %.4f%n", x);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        LinearEquation eq = new LinearEquation(a, b);
        eq.solve();

        sc.close();
    }
}