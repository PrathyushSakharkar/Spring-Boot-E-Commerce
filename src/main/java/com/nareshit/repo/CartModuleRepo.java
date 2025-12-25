package com.nareshit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.entity.BookModule;
import com.nareshit.entity.CartModule;
import com.nareshit.entity.Customer;

public interface CartModuleRepo extends JpaRepository<CartModule, Long> {

	CartModule findByCustomerAndBookModule(Customer customer, BookModule bookModule);

}
