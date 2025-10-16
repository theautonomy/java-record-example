package com.example.records;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for ApiResponse record demonstrating: - Generic type parameters - Static factory
 * methods - DTOs and value objects
 */
class ApiResponseTest {

    @Test
    void testBasicRecordCreation() {
        ApiResponse<String> response = new ApiResponse<>(true, "test data", "Success", 200);

        assertTrue(response.success());
        assertEquals("test data", response.data());
        assertEquals("Success", response.message());
        assertEquals(200, response.statusCode());
    }

    @Test
    void testSuccessFactoryMethod() {
        ApiResponse<String> response = ApiResponse.success("User created successfully");

        assertTrue(response.success());
        assertEquals("User created successfully", response.data());
        assertEquals("Success", response.message());
        assertEquals(200, response.statusCode());
    }

    @Test
    void testErrorFactoryMethod() {
        ApiResponse<String> response = ApiResponse.error("User not found", 404);

        assertFalse(response.success());
        assertNull(response.data());
        assertEquals("User not found", response.message());
        assertEquals(404, response.statusCode());
    }

    @Test
    void testGenericWithCustomObject() {
        Person person = new Person("Alice", 30);
        ApiResponse<Person> response = ApiResponse.success(person);

        assertTrue(response.success());
        assertEquals(person, response.data());
        assertEquals("Alice", response.data().name());
        assertEquals(30, response.data().age());
    }

    @Test
    void testGenericWithInteger() {
        ApiResponse<Integer> response = ApiResponse.success(42);

        assertTrue(response.success());
        assertEquals(42, response.data());
    }

    @Test
    void testGenericWithNull() {
        ApiResponse<String> response = new ApiResponse<>(false, null, "Error", 500);

        assertFalse(response.success());
        assertNull(response.data());
    }

    @Test
    void testErrorWithDifferentStatusCodes() {
        ApiResponse<String> response400 = ApiResponse.error("Bad Request", 400);
        ApiResponse<String> response404 = ApiResponse.error("Not Found", 404);
        ApiResponse<String> response500 = ApiResponse.error("Internal Server Error", 500);

        assertEquals(400, response400.statusCode());
        assertEquals(404, response404.statusCode());
        assertEquals(500, response500.statusCode());
    }

    @Test
    void testEquality() {
        ApiResponse<String> response1 = ApiResponse.success("data");
        ApiResponse<String> response2 = ApiResponse.success("data");
        ApiResponse<String> response3 = ApiResponse.error("error", 404);

        assertEquals(response1, response2);
        assertNotEquals(response1, response3);
    }

    @Test
    void testHashCode() {
        ApiResponse<String> response1 = ApiResponse.success("data");
        ApiResponse<String> response2 = ApiResponse.success("data");

        assertEquals(response1.hashCode(), response2.hashCode());
    }

    @Test
    void testToString() {
        ApiResponse<String> response = ApiResponse.success("test");
        String str = response.toString();

        assertTrue(str.contains("true"));
        assertTrue(str.contains("test"));
        assertTrue(str.contains("Success"));
        assertTrue(str.contains("200"));
    }

    @Test
    void testGenericWithComplexObject() {
        Rectangle rectangle = new Rectangle(5.0, 3.0);
        ApiResponse<Rectangle> response = ApiResponse.success(rectangle);

        assertTrue(response.success());
        assertEquals(rectangle, response.data());
        assertEquals(15.0, response.data().area());
    }
}
