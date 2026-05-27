package com.stschool.ecommerce_mongodb.dtos.response;

import lombok.Data;

@Data
public class AddressDto {
    private String street;
    private String city;
    private String state;
    private String zipCode;
}

