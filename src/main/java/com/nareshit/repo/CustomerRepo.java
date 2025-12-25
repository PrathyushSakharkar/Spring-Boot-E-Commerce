package com.nareshit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long>{

}
