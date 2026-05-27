package com.stschool.ecommerce_mongodb.dtos.request;

import lombok.Data;

@Data
public class SignupRequestDto {
    private String name;
    private String email;
    private String phoneNo;
    private String password;

}
