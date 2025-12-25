package com.nareshit.service;

import java.util.List;

import com.nareshit.entity.CartModule;

public interface CartModuleService {

	public CartModule addToCart(Long customer_id, Long book_id, int quantity);

	public void deleteCart(Long id);

	public List<CartModule> getAllCart();
	
}
