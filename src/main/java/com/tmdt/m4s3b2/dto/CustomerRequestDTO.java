package com.tmdt.m4s3b2.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerRequestDTO {
    private String fullName;
    private String email;
    private String password;
}
