/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex_loop;

public class CompactMultiplicationTable {
    private int startRow;
    private int endRow;
    private int maxMultiplier;

    public CompactMultiplicationTable() {
        this.startRow = 2;
        this.endRow = 10;
        this.maxMultiplier = 10;
    }

    public CompactMultiplicationTable(int startRow, int endRow, int maxMultiplier) {
        this.startRow = startRow;
        this.endRow = endRow;
        this.maxMultiplier = maxMultiplier;
    }

    public int getStartRow() {
        return startRow;
    }

    public void setStartRow(int startRow) {
        this.startRow = startRow;
    }

    public int getEndRow() {
        return endRow;
    }

    public void setEndRow(int endRow) {
        this.endRow = endRow;
    }

    public int getMaxMultiplier() {
        return maxMultiplier;
    }

    public void setMaxMultiplier(int maxMultiplier) {
        this.maxMultiplier = maxMultiplier;
    }

    // Print compact multiplication table using nested loops
    // In bang cuu chuong rut gon bang vong lap long nhau
    public void printCompactTable() {
        System.out.println("Compact multiplication table (rows " + startRow + "-" + endRow + "):");
        for (int row = startRow; row <= endRow; row++) {
            for (int col = 1; col <= maxMultiplier; col++) {
                System.out.printf("%4d", row * col);
            }
            System.out.println();
        }
    }

    @Override
    public String toString() {
        return "CompactMultiplicationTable{" + "startRow=" + startRow + ", endRow=" + endRow + ", maxMultiplier=" + maxMultiplier + '}';
    }

    public static void main(String[] args) {
        CompactMultiplicationTable compactTable = new CompactMultiplicationTable();
        compactTable.printCompactTable();
    }
}