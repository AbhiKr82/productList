package com.example.product.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

public class ExceptionResponseDTO {

    private String apiPath;
    private HttpStatus httpStatus;
    private String message;
    private LocalDateTime localDateTime;

    public ExceptionResponseDTO(String apiPath, HttpStatus httpStatus, String message, LocalDateTime localDateTime) {
        this.apiPath = apiPath;
        this.httpStatus = httpStatus;
        this.message = message;
        this.localDateTime = localDateTime;
    }

    public String getApiPath() {
        return apiPath;
    }

    public void setApiPath(String apiPath) {
        this.apiPath = apiPath;
    }

    public HttpStatus getHttpStatus() {
        return httpStatus;
    }

    public void setHttpStatus(HttpStatus httpStatus) {
        this.httpStatus = httpStatus;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }
}
