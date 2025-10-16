package com.example.records;

/** Rectangle record demonstrating: - Instance methods - Static factory methods */
public record Rectangle(double width, double height) {

    // Instance method
    public double area() {
        return width * height;
    }

    // Static factory method
    public static Rectangle square(double side) {
        return new Rectangle(side, side);
    }
}
