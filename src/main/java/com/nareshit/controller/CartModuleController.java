package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.CartModule;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.CartModuleService;
import com.nareshit.utility.Constants;

@RestController
public class CartModuleController {

	@Autowired CartModuleService cartModuleService;
	
	
	@PostMapping("/addTOCart")
	public ResponseEntity<ResponseMessage> itemAddedToCart(@RequestParam Long customer_id , @RequestParam Long book_id , @RequestParam int quantity){
		
		try {
			
				CartModule toCart = cartModuleService.addToCart(customer_id, book_id , quantity);
				
				if(toCart != null) {
					return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "item added to cart successfully", toCart));
				}else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "failed to add item to cart", toCart));
				}
			
		}catch(Exception e) {
			
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "internal derver error is caused"));
		}

	}

	@DeleteMapping("/removeCart/{id}")
	public ResponseEntity<ResponseMessage> removeFromCart( @PathVariable Long id){
		
		cartModuleService.deleteCart(id);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "item from cart is deleted successfully"));
	}
	
	@GetMapping("/reteieveCart")
	public ResponseEntity<ResponseMessage> retrieveCart(){
		
			try {
				List<CartModule> allCart = cartModuleService.getAllCart();
				
				if(allCart != null) {
					return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "All Cart", allCart));
				}else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "failed to get cart"));
				}
			}catch(Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "internal failure"));
				
			}
	}
}
