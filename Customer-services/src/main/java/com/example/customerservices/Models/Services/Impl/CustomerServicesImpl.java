package com.example.customerservices.Models.Services.Impl;

import com.example.customerservices.Exception.HttpFoundException;
import com.example.customerservices.Models.Entities.Customer;
import com.example.customerservices.Models.Respository.CustomerRespository;
import com.example.customerservices.Models.Services.CustomerServices;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class CustomerServicesImpl implements CustomerServices {
    private final CustomerRespository customerRespository;
    @Override
    public List<Customer> findAll(){
        return customerRespository.findAll();
    }
    @Override
    public Customer findById(Long id) {
        return customerRespository.findById(id)
                .orElseThrow(() -> new HttpFoundException("Customer not found with id: " + id));
    }
}
