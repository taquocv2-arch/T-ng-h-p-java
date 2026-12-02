/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ex4;

public class MyPointer2D {
    private double x;
    private double y;

    public MyPointer2D() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public MyPointer2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    // Display pointer coordinates
    // Hien thi toan bo thong tin diem
    public void display() {
        System.out.printf("Pointer2D(x = %.2f, y = %.2f)%n", x, y);
    }

    // Calculate distance from this pointer to another pointer
    // Tinh khoang cach tu diem hien tai den mot diem khac
    public double distance(MyPointer2D other) {
        double dx = this.x - other.x;
        double dy = this.y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}