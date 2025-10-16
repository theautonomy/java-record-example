package com.example.records;

/**
 * Person record demonstrating: - Basic record syntax - Compact constructor with validation -
 * Additional constructor
 */
public record Person(String name, int age) {

    // Compact constructor with validation
    public Person {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Invalid age: " + age);
        }
        name = name.trim();
    }

    // Additional constructor
    public Person(String name) {
        this(name, 0);
    }
}
