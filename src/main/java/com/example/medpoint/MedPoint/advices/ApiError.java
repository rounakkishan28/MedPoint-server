package com.example.medpoint.MedPoint.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;

@Builder
@Data
public class ApiError {

    private String message;
    private List<String> errors;
    private HttpStatus status;
}
