/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex_loop;

import java.util.Scanner;

public class FactorialCalculator {
    private int n;

    public FactorialCalculator() {
        this.n = 0;
    }

    public FactorialCalculator(int n) {
        this.n = n;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    // Calculate factorial of n; returns -1 if n is negative
    // Tinh giai thua cua n; tra ve -1 neu n am
    public long calculateFactorial() {
        if (n < 0) {
            return -1L;
        }
        long result = 1L;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public void displayResult() {
        long factorial = calculateFactorial();
        if (factorial < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println(n + "! = " + factorial);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a non-negative integer N: ");
        int inputN = sc.nextInt();

        FactorialCalculator calc = new FactorialCalculator(inputN);
        calc.displayResult();

        sc.close();
    }
}