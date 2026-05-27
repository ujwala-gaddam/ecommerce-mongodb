package com.stschool.ecommerce_mongodb.repository;

import com.stschool.ecommerce_mongodb.document.Customer;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends MongoRepository<Customer, String> {
    Optional<Customer> findByEmail(String email);
}