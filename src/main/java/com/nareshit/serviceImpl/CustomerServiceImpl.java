package com.nareshit.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.entity.Customer;
import com.nareshit.exception.CustomerIdNotFoundException;
import com.nareshit.repo.CustomerRepo;
import com.nareshit.service.CustomerService;


@Service
public class CustomerServiceImpl implements CustomerService {

	@Autowired CustomerRepo customerRepo;
	
	
	
	@Override
	public Customer insertNewCustomer(Customer customer) {
		
		Customer customerSave = customerRepo.save(customer);
		
		return customerSave;
	}

	@Override
	public Customer updateCustomerInfo(Customer customer) {
		
		
		Customer save = customerRepo.save(customer);
		
		return save;
		
	}

	@Override
	public Customer getUserNameById(long id) {
		 	Optional<Customer> byId = customerRepo.findById(id);
		 	
		 	if(!byId.isPresent()) {
		 		
		 		throw new CustomerIdNotFoundException("Customer Id not found");
		 	}
		 	
		 	Customer customer = byId.get();
		 	
		 	return customer;
	}

	@Override
	public Customer createdOrUpdatessCustmers(Customer custmer) {

		if (custmer.getId() == null) {

			customerRepo.save(custmer);

		} else {

			Optional<Customer> byId = customerRepo.findById(custmer.getId());
			if (byId.isPresent()) {
				Customer existData = byId.get();
				existData.setName(custmer.getName());
				existData.setEmail(custmer.getEmail());
				customerRepo.save(existData);

			} else {

				throw new RuntimeException("Custmer Not Found");
			}
		}
		return custmer;
	}

	@Override
	public List<Customer> getAllCustomer() {
		
		List<Customer> list = customerRepo.findAll();
		
		return list;
	}
	

}
