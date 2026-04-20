package com.tmdt.m4s3b2.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ApiResponseError {
    private String timestamp;
    private int status;
    private String error;
    private String message;
}
