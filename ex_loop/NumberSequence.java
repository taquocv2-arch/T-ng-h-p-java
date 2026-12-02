/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex_loop;

public class NumberSequence {
    private int start;
    private int end;

    public NumberSequence() {
        this.start = 1;
        this.end = 10;
    }

    public NumberSequence(int start, int end) {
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

    // Print numbers in ascending order from start to end
    // In cac so theo thu tu tang dan tu start den end
    // bài 1
    public void printAscending() {
        System.out.println("Ascending order (" + start + " to " + end + "):");
        for (int i = start; i <= end; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
    // bài 2
    // Print numbers in descending order from end down to start
    // In cac so theo thu tu giam dan tu end ve start
    public void printDescending() {
        System.out.println("Descending order (" + end + " down to " + start + "):");
        for (int i = end; i >= start; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        NumberSequence seq = new NumberSequence(1, 10);
        seq.printAscending();
        seq.printDescending();
    }
}