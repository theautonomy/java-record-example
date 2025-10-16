package com.example.records;

/**
 * Main application demonstrating various Java Record features based on examples from
 * java-records-guide
 */
public class RecordExamplesApp {

    public static void main(String[] args) {
        System.out.println("=== Java Record Usage Examples ===\n");

        // 1. Basic Person record with validation
        demonstratePerson();

        // 2. Rectangle record with methods
        demonstrateRectangle();

        // 3. Temperature record with custom toString
        demonstrateTemperature();

        // 4. Generic ApiResponse record
        demonstrateApiResponse();
    }

    private static void demonstratePerson() {
        System.out.println("1. Person Record (Basic + Validation)");
        System.out.println("--------------------------------------");

        // Using primary constructor
        Person person1 = new Person("Alice", 30);
        System.out.println("Name: " + person1.name());
        System.out.println("Age: " + person1.age());
        System.out.println("ToString: " + person1);

        // Using additional constructor
        Person person2 = new Person("Bob");
        System.out.println("\nUsing additional constructor:");
        System.out.println("Name: " + person2.name());
        System.out.println("Age: " + person2.age());

        // Demonstrating validation
        System.out.println("\nTesting validation:");
        try {
            new Person("", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new Person("Charlie", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Demonstrating name trimming
        Person person3 = new Person("  David  ", 40);
        System.out.println("\nName trimming test: '" + person3.name() + "'");

        System.out.println();
    }

    private static void demonstrateRectangle() {
        System.out.println("2. Rectangle Record (Instance & Static Methods)");
        System.out.println("------------------------------------------------");

        Rectangle rect = new Rectangle(5.0, 3.0);
        System.out.println("Rectangle: " + rect);
        System.out.println("Width: " + rect.width());
        System.out.println("Height: " + rect.height());
        System.out.println("Area: " + rect.area());

        // Using static factory method
        Rectangle square = Rectangle.square(4.0);
        System.out.println("\nSquare created with factory method: " + square);
        System.out.println("Area: " + square.area());

        System.out.println();
    }

    private static void demonstrateTemperature() {
        System.out.println("3. Temperature Record (Custom toString Override)");
        System.out.println("-------------------------------------------------");

        Temperature temp1 = new Temperature(25.0);
        System.out.println("Temperature 1: " + temp1);

        Temperature temp2 = new Temperature(0.0);
        System.out.println("Temperature 2: " + temp2);

        Temperature temp3 = new Temperature(100.0);
        System.out.println("Temperature 3: " + temp3);
        System.out.println("In Fahrenheit: " + temp3.toFahrenheit());

        System.out.println();
    }

    private static void demonstrateApiResponse() {
        System.out.println("4. ApiResponse Record (Generics & DTOs)");
        System.out.println("----------------------------------------");

        // Success response
        ApiResponse<String> successResponse = ApiResponse.success("User created successfully");
        System.out.println("Success: " + successResponse.success());
        System.out.println("Data: " + successResponse.data());
        System.out.println("Message: " + successResponse.message());
        System.out.println("Status Code: " + successResponse.statusCode());

        // Error response
        ApiResponse<String> errorResponse = ApiResponse.error("User not found", 404);
        System.out.println("\nError: " + !errorResponse.success());
        System.out.println("Data: " + errorResponse.data());
        System.out.println("Message: " + errorResponse.message());
        System.out.println("Status Code: " + errorResponse.statusCode());

        // Generic type example with custom object
        Person person = new Person("Alice", 30);
        ApiResponse<Person> personResponse = ApiResponse.success(person);
        System.out.println("\nPerson Response: " + personResponse);

        System.out.println();
    }
}
