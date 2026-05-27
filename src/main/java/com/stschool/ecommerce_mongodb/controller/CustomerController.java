package com.stschool.ecommerce_mongodb.controller;

import com.stschool.ecommerce_mongodb.dtos.request.SignupRequestDto;
import com.stschool.ecommerce_mongodb.dtos.response.CustomerDto;
import com.stschool.ecommerce_mongodb.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {
    private final CustomerService customerService;
    @PostMapping
    public ResponseEntity<CustomerDto> save(@RequestBody SignupRequestDto signupRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(customerService.save(signupRequestDto));
    }


}