package com.stschool.ecommerce_mongodb.document;

import com.stschool.ecommerce_mongodb.enums.CustomerStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Document(collection="customers")
public class Customer {

    @Id
    private String id;
    private String name;
    private String email;
    private String phone;
    private CustomerStatus customerStatus;
    private List<Address> addresses;
    private LocalDateTime CreatedAt;


}