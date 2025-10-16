package com.example.records;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for Person record demonstrating: - Basic record functionality (accessors, equals,
 * hashCode, toString) - Compact constructor validation - Additional constructor - Input trimming
 */
class PersonTest {

    @Test
    void testBasicRecordCreation() {
        Person person = new Person("Alice", 30);

        assertEquals("Alice", person.name());
        assertEquals(30, person.age());
    }

    @Test
    void testAdditionalConstructor() {
        Person person = new Person("Bob");

        assertEquals("Bob", person.name());
        assertEquals(0, person.age());
    }

    @Test
    void testNameTrimming() {
        Person person = new Person("  David  ", 40);

        assertEquals("David", person.name());
        assertEquals(40, person.age());
    }

    @Test
    void testValidationBlankName() {
        Exception exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> {
                            new Person("", 25);
                        });

        assertEquals("Name cannot be blank", exception.getMessage());
    }

    @Test
    void testValidationNullName() {
        Exception exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> {
                            new Person(null, 25);
                        });

        assertEquals("Name cannot be blank", exception.getMessage());
    }

    @Test
    void testValidationNegativeAge() {
        Exception exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> {
                            new Person("Charlie", -5);
                        });

        assertEquals("Invalid age: -5", exception.getMessage());
    }

    @Test
    void testValidationAgeTooHigh() {
        Exception exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> {
                            new Person("Charlie", 200);
                        });

        assertEquals("Invalid age: 200", exception.getMessage());
    }

    @Test
    void testValidationBoundaryAges() {
        // Valid boundary cases
        assertDoesNotThrow(() -> new Person("Alice", 0));
        assertDoesNotThrow(() -> new Person("Bob", 150));
    }

    @Test
    void testEquality() {
        Person person1 = new Person("Alice", 30);
        Person person2 = new Person("Alice", 30);
        Person person3 = new Person("Bob", 30);

        assertEquals(person1, person2);
        assertNotEquals(person1, person3);
    }

    @Test
    void testHashCode() {
        Person person1 = new Person("Alice", 30);
        Person person2 = new Person("Alice", 30);

        assertEquals(person1.hashCode(), person2.hashCode());
    }

    @Test
    void testToString() {
        Person person = new Person("Alice", 30);
        String str = person.toString();

        assertTrue(str.contains("Alice"));
        assertTrue(str.contains("30"));
    }
}
