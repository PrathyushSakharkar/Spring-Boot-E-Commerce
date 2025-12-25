package com.nareshit.controller;

import java.net.HttpURLConnection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.model.OrderDTO;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.OrderModuleService;
import com.nareshit.utility.Constants;

@RestController
public class OrderModuleController {

	@Autowired OrderModuleService orderModuleService;
	
	@PostMapping("/place")
	public ResponseEntity<ResponseMessage> placeOrder(@RequestBody OrderDTO dto){
		
		try {
			String saveOrder = orderModuleService.saveOrder(dto);
			
			if(saveOrder.toLowerCase().contains("success")) {
				 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED,Constants.SUCCESS,"Order placed successfully",
		                    saveOrder));
			}else {
			
	            return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,Constants.FAILED,"Order placement failed" , saveOrder));
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,Constants.FAILED,
	                "Internal server error"));
			
		}
		
	}
	
}
