package com.example.customerservices.Models.Respository;

import com.example.customerservices.Models.Entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRespository extends JpaRepository<Customer,Long> {
}
