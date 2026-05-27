package com.stschool.ecommerce_mongodb.service;


import com.stschool.ecommerce_mongodb.document.Customer;
import com.stschool.ecommerce_mongodb.dtos.request.SignupRequestDto;
import com.stschool.ecommerce_mongodb.dtos.response.CustomerDto;
import com.stschool.ecommerce_mongodb.exceptions.CustomerExistsException;
import com.stschool.ecommerce_mongodb.exceptions.CustomerNotFoundException;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

        CustomerDto save(SignupRequestDto signupRequestDto);

        Optional<CustomerDto> getByEmail(String email);

        CustomerDto getById(String id);

        List<CustomerDto> getAllCustomers();

        CustomerDto update(String id, CustomerDto customerDto);

        void delete(String id);
}