/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex_loop;

/**
 *
 * @author sonvi
 */
import java.util.Scanner;
public class MultiplicationTable {
  
    private int number;

    public MultiplicationTable() {
        this.number = 1;
    }

    public MultiplicationTable(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    // Print multiplication table for this number from 1 to 10
    // In bang nhan cua so hien tai voi cac so tu 1 den 10
    public void printTable() {
        System.out.println("Multiplication table for " + number + " (1 to 10):");
        for (int i = 1; i <= 10; i++) {
            System.out.println(number + " x " + i + " = " + (number * i));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer n: ");
        int n = sc.nextInt();

        MultiplicationTable table = new MultiplicationTable(n);
        table.printTable();

        sc.close();
    }

}
