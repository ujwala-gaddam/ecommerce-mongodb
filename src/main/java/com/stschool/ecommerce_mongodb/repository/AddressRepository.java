package com.stschool.ecommerce_mongodb.repository;

import com.stschool.ecommerce_mongodb.document.Address;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AddressRepository extends MongoRepository<Address, String> {

}
