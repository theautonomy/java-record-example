package com.example.records;

/**
 * Temperature record demonstrating: - Overriding generated methods (toString) - Custom instance
 * methods
 */
public record Temperature(double celsius) {

    @Override
    public String toString() {
        return String.format("%.1f°C (%.1f°F)", celsius, toFahrenheit());
    }

    public double toFahrenheit() {
        return celsius * 9 / 5 + 32;
    }
}
