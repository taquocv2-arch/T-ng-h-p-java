/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex5;

import java.util.Scanner;

public class MainEx5 {
    private static Line readLine(Scanner sc, String label) {
        System.out.printf("Enter %s start point (x1 y1): ", label);
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.printf("Enter %s end point (x2 y2): ", label);
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        return new Line(new Point(x1, y1), new Point(x2, y2));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Line line1 = readLine(sc, "Line 1");
        Line line2 = readLine(sc, "Line 2");

        double len1 = line1.getLength();
        double len2 = line2.getLength();

        System.out.println(line1);
        System.out.println(line2);

        // Compare two lengths using standard small threshold for double
        // So sanh do dai 2 doan thang dung sai so nho cho so thuc double
        if (Math.abs(len1 - len2) < 1e-9) {
            System.out.println("Line 1 and Line 2 have equal length.");
        } else if (len1 > len2) {
            System.out.println("Line 1 is longer than Line 2.");
        } else {
            System.out.println("Line 2 is longer than Line 1.");
        }

        sc.close();
    }
}