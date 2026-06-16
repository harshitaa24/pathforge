package com.example.PathForge.dto;

public class ApiResponse {

    private boolean success;
    private String message;
    private String platform;

    // Existing constructor
    public ApiResponse(boolean success,
                       String message) {

        this.success = success;
        this.message = message;
    }

    // New constructor for login response
    public ApiResponse(boolean success,
                       String message,
                       String platform) {

        this.success = success;
        this.message = message;
        this.platform = platform;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public String getPlatform() {
        return platform;
    }
}