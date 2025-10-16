package com.example.records;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for Rectangle record demonstrating: - Instance methods - Static factory methods - Area
 * calculation
 */
class RectangleTest {

    @Test
    void testBasicRecordCreation() {
        Rectangle rect = new Rectangle(5.0, 3.0);

        assertEquals(5.0, rect.width());
        assertEquals(3.0, rect.height());
    }

    @Test
    void testAreaCalculation() {
        Rectangle rect = new Rectangle(5.0, 3.0);

        assertEquals(15.0, rect.area());
    }

    @Test
    void testAreaWithDecimals() {
        Rectangle rect = new Rectangle(2.5, 4.5);

        assertEquals(11.25, rect.area(), 0.001);
    }

    @Test
    void testStaticFactoryMethodSquare() {
        Rectangle square = Rectangle.square(4.0);

        assertEquals(4.0, square.width());
        assertEquals(4.0, square.height());
        assertEquals(16.0, square.area());
    }

    @Test
    void testSquareWithDifferentSize() {
        Rectangle square = Rectangle.square(7.5);

        assertEquals(7.5, square.width());
        assertEquals(7.5, square.height());
        assertEquals(56.25, square.area(), 0.001);
    }

    @Test
    void testEquality() {
        Rectangle rect1 = new Rectangle(5.0, 3.0);
        Rectangle rect2 = new Rectangle(5.0, 3.0);
        Rectangle rect3 = new Rectangle(3.0, 5.0);

        assertEquals(rect1, rect2);
        assertNotEquals(rect1, rect3);
    }

    @Test
    void testHashCode() {
        Rectangle rect1 = new Rectangle(5.0, 3.0);
        Rectangle rect2 = new Rectangle(5.0, 3.0);

        assertEquals(rect1.hashCode(), rect2.hashCode());
    }

    @Test
    void testToString() {
        Rectangle rect = new Rectangle(5.0, 3.0);
        String str = rect.toString();

        assertTrue(str.contains("5.0"));
        assertTrue(str.contains("3.0"));
    }

    @Test
    void testZeroDimensions() {
        Rectangle rect = new Rectangle(0.0, 5.0);

        assertEquals(0.0, rect.area());
    }
}
