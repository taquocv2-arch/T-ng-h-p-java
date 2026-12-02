/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex_loop;

/**
 *
 * @author sonvi
 */
public class OddNumberPrinter {

    private int start;
    private int end;

    public OddNumberPrinter() {
        this.start = 1;
        this.end = 10;
    }

    public OddNumberPrinter(int start, int end) {
        this.start = start;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public int getEnd() {
        return end;
    }

    public void setEnd(int end) {
        this.end = end;
    }

    // Print all odd numbers within [start, end]
    // In tat ca so le trong khoang [start, end]
    public void printOddNumbers() {
        System.out.println("Odd numbers (" + start + " to " + end + "):");
        for (int i = start; i <= end; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        OddNumberPrinter oddPrinter = new OddNumberPrinter(1, 10);
        oddPrinter.printOddNumbers();
    }
}

