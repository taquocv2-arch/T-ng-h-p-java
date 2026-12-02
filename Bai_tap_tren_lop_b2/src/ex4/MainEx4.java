/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex4;

import java.util.Scanner;

public class MainEx4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x and y for point A: ");
        double xA = sc.nextDouble();
        double yA = sc.nextDouble();

        System.out.print("Enter x and y for point B: ");
        double xB = sc.nextDouble();
        double yB = sc.nextDouble();

        MyPointer2D a = new MyPointer2D(xA, yA);
        MyPointer2D b = new MyPointer2D(xB, yB);

        System.out.print("Point A: ");
        a.display();

        System.out.print("Point B: ");
        b.display();

        System.out.printf("Distance between A and B: %.4f%n", a.distance(b));

        sc.close();
    }
}