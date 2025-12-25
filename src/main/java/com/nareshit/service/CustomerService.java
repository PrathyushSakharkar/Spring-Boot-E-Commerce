package com.nareshit.service;

import java.util.List;

import com.nareshit.entity.Customer;

public interface CustomerService {

 public Customer insertNewCustomer(Customer customer);

 public Customer updateCustomerInfo(Customer customer);

 public Customer getUserNameById(long id);

 public Customer createdOrUpdatessCustmers(Customer custmer);

 public List<Customer> getAllCustomer();

 


}
