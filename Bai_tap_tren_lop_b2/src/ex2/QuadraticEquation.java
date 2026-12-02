/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex2;

import java.util.Scanner;

public class QuadraticEquation {
    private double a;
    private double b;
    private double c;

    public QuadraticEquation() {
        this.a = 0.0;
        this.b = 0.0;
        this.c = 0.0;
    }

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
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

    public double getC() {
        return c;
    }

    public void setC(double c) {
        this.c = c;
    }

    // Business logic method to solve quadratic equation
    // Phuong thuc xu ly nghiep vu giai phuong trinh bac hai
    public void solve() {
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    System.out.println("Infinitely many solutions.");
                } else {
                    System.out.println("No solution.");
                }
            } else {
                double x = -c / b;
                System.out.printf("Linear solution: x = %.4f%n", x);
            }
        } else {
            double delta = b * b - 4 * a * c;

            if (delta < 0) {
                System.out.println("No real roots.");
            } else if (delta == 0) {
                double x = -b / (2 * a);
                System.out.printf("Double root: x1 = x2 = %.4f%n", x);
            } else {
                double sqrtDelta = Math.sqrt(delta);
                double x1 = (-b + sqrtDelta) / (2 * a);
                double x2 = (-b - sqrtDelta) / (2 * a);
                System.out.printf("Two distinct roots: x1 = %.4f, x2 = %.4f%n", x1, x2);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        QuadraticEquation eq = new QuadraticEquation(a, b, c);
        eq.solve();

        sc.close();
    }
}