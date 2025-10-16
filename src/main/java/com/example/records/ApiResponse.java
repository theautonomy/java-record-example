package com.example.records;

/**
 * ApiResponse record demonstrating: - Generic type parameters - Static factory methods for common
 * use cases - DTOs and value objects
 */
public record ApiResponse<T>(boolean success, T data, String message, int statusCode) {
    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, data, "Success", 200);
    }

    public static <T> ApiResponse<T> error(String message, int statusCode) {
        return new ApiResponse<>(false, null, message, statusCode);
    }
}
