package com.banking.auth.dto;
public class APIResponse<T> {

    private String message;   // Response message (success/failure/other info)
    private int status;       // HTTP-like status code (200, 201, 400, 500 etc.)
    private T data;           // Actual payload (UserDto, List<UserDto>, String, etc.)

    public APIResponse() {}

    public APIResponse(String message, int status, T data) {
        this.message = message;
        this.status = status;
        this.data = data;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
