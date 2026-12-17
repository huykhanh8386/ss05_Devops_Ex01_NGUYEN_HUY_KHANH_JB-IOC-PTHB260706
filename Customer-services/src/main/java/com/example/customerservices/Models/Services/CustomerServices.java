package com.example.customerservices.Models.Services;

import com.example.customerservices.Models.Entities.Customer;

import java.util.List;

public interface CustomerServices {
    List<Customer> findAll();
    Customer findById(Long id);
}
