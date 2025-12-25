package com.nareshit.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nareshit.entity.BookModule;
import com.nareshit.entity.CartModule;
import com.nareshit.entity.Customer;
import com.nareshit.exception.BookIdNotFoundException;
import com.nareshit.exception.CustomerIdNotFoundException;
import com.nareshit.repo.BookModuleRepo;
import com.nareshit.repo.CartModuleRepo;
import com.nareshit.repo.CustomerRepo;
import com.nareshit.service.CartModuleService;
@Service
public class CartModuleServiceImpl implements CartModuleService {
	
	@Autowired
	private CartModuleRepo cartModuleRepo;
	
	@Autowired
	private CustomerRepo customerRepo;
	
	@Autowired
	private BookModuleRepo bookModuleRepo;
	
	@Override
	public CartModule addToCart(Long customer_id, Long book_id, int quantity) {
		
		Customer customer =  customerRepo.findById(customer_id)
							 .orElseThrow(()-> new CustomerIdNotFoundException("Customer of this is id is unvailable"));
		
		BookModule bookModule =  bookModuleRepo.findById(book_id)
				 .orElseThrow(()-> new BookIdNotFoundException("Book with id not found"));
		
		CartModule cartItem = cartModuleRepo.findByCustomerAndBookModule(customer , bookModule );
		
		if(cartItem != null) {
			cartItem.setQuantity(cartItem.getQuantity() + quantity);
		}else {
			cartItem = new CartModule(quantity, bookModule, customer);
		}
		
		cartItem.setTotalPrice(cartItem.getQuantity() * bookModule.getPrice());
		
		return cartModuleRepo.save(cartItem);
	}

	@Override
	public void deleteCart(Long id) {
		
		CartModule cart = cartModuleRepo.getById(id);
		
		cartModuleRepo.delete(cart);
		
	}

	 @Override
	public List<CartModule> getAllCart() {
		
		 List<CartModule> list = cartModuleRepo.findAll();
		 
		 
		return list;
	}

}
