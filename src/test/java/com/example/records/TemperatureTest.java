package com.example.records;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for Temperature record demonstrating: - Overriding generated methods (toString) -
 * Custom instance methods - Temperature conversion
 */
class TemperatureTest {

    @Test
    void testBasicRecordCreation() {
        Temperature temp = new Temperature(25.0);

        assertEquals(25.0, temp.celsius());
    }

    @Test
    void testToFahrenheitConversion() {
        Temperature temp = new Temperature(25.0);
        double fahrenheit = temp.toFahrenheit();

        assertEquals(77.0, fahrenheit, 0.001);
    }

    @Test
    void testFreezingPoint() {
        Temperature temp = new Temperature(0.0);

        assertEquals(32.0, temp.toFahrenheit(), 0.001);
    }

    @Test
    void testBoilingPoint() {
        Temperature temp = new Temperature(100.0);

        assertEquals(212.0, temp.toFahrenheit(), 0.001);
    }

    @Test
    void testNegativeTemperature() {
        Temperature temp = new Temperature(-40.0);

        assertEquals(-40.0, temp.toFahrenheit(), 0.001);
    }

    @Test
    void testCustomToString() {
        Temperature temp = new Temperature(25.0);
        String str = temp.toString();

        assertTrue(str.contains("25.0°C"));
        assertTrue(str.contains("77.0°F"));
    }

    @Test
    void testCustomToStringWithZero() {
        Temperature temp = new Temperature(0.0);
        String str = temp.toString();

        assertTrue(str.contains("0.0°C"));
        assertTrue(str.contains("32.0°F"));
    }

    @Test
    void testCustomToStringWithHundred() {
        Temperature temp = new Temperature(100.0);
        String str = temp.toString();

        assertTrue(str.contains("100.0°C"));
        assertTrue(str.contains("212.0°F"));
    }

    @Test
    void testEquality() {
        Temperature temp1 = new Temperature(25.0);
        Temperature temp2 = new Temperature(25.0);
        Temperature temp3 = new Temperature(30.0);

        assertEquals(temp1, temp2);
        assertNotEquals(temp1, temp3);
    }

    @Test
    void testHashCode() {
        Temperature temp1 = new Temperature(25.0);
        Temperature temp2 = new Temperature(25.0);

        assertEquals(temp1.hashCode(), temp2.hashCode());
    }
}
