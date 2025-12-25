package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.Customer;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.CustomerService;
import com.nareshit.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class CustomerController {

	@Autowired CustomerService customerService;
	
	@Autowired
    private Environment env;
	
	@Operation(summary = "Create Customer",description = "e commerece online books store the Customer info")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "Customer register successfully"),
     @ApiResponse(responseCode = "400",description = "Customer register failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	
	@PostMapping("/insertcustomer")
	public ResponseEntity<ResponseMessage> insertCustomer(@RequestBody Customer customer) {
		
		try {
			if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName().isEmpty() || customer.getName()==null) {
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail & password can not be empty"));
				
			}
			
			 Customer newCustomer = customerService.insertNewCustomer(customer);
			
			if(newCustomer != null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Customer Registration done successfully", newCustomer));
			}
			else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Customer registration Failed "));
			}
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	
	
	}
	
	@Operation(summary = "Update Customer",description = "Update Customer info")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "Customer info updated successfully"),
     @ApiResponse(responseCode = "400",description = "Customer info update failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	
	@PutMapping("/updatecustomerinfo")
	public ResponseEntity<ResponseMessage> updateCustomer(@RequestBody Customer customer) {
		
		try {
			if(customer.getEmail()==null || customer.getEmail().isEmpty() || customer.getName().isEmpty() || customer.getName()==null) {
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail & password can not be empty"));
				
			}
			
			 Customer newCustomer = customerService.updateCustomerInfo(customer);
			
			if(newCustomer != null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Customer Update done successfully", newCustomer));
			}
			else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "Customer Update Failed "));
			}
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	
	
	}
	
	
	
	
	
	@Operation(summary = "get Customer info ",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user info fetched successfully"),
     @ApiResponse(responseCode = "400",description = "user info fetching failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@GetMapping("/customerInfo/{id}")
	public ResponseEntity<ResponseMessage> getCustomerInfo(@PathVariable long id){
		
	
		  Customer userNameById = customerService.getUserNameById(id);
		
		if(userNameById!= null) {
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "User name is retrived successfully", userNameById));
		}
		else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User name retriving is failed "));
		}
	
	
	
}
	
	@Operation(summary = "create or update Customer info ",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user info fetched successfully"),
     @ApiResponse(responseCode = "400",description = "user info fetching failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@PostMapping("/custmersaveOrupdates")
	public ResponseEntity<ResponseMessage> custmerORUpdates(@RequestBody Customer custmer) {
	   
		try {
		if(custmer.getEmail()==null || custmer.getEmail().isEmpty() || custmer.getName() ==null || custmer.getName().isEmpty()) {
			
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "email and name cannot be empty"));
		}
		if(custmer.getId()==null) {
		
			Customer createdOrUpdatessCustmers = customerService.createdOrUpdatessCustmers(custmer);
	       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "custmer saved successfully", createdOrUpdatessCustmers));
		
		 }else {
			 Customer createdOrUpdatessCustmers = customerService.createdOrUpdatessCustmers(custmer);
			       return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "custmer updated successfully", createdOrUpdatessCustmers));

		 }}catch (Exception e) {
			 return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	}
	
	
	
	
	@Operation(summary = "get Customer info ",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user info fetched successfully"),
     @ApiResponse(responseCode = "400",description = "user info fetching failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@GetMapping("/getAllcustomerInfo")
	public ResponseEntity<ResponseMessage> getAllCustomerDetails(){
		
	try {
		  List<Customer> allCustomer = customerService.getAllCustomer();
		
			if(allCustomer!= null) {
				return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "User name is retrived successfully", allCustomer));
			}
			else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User name retriving is failed "));
			}
	    }catch(Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server faild "));
			}
	
	}
	@Operation(summary = "get Customer info ",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user info fetched successfully"),
     @ApiResponse(responseCode = "400",description = "user info fetching failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@GetMapping("/getProfile")
	public String getActiveProfile() {
		String[] activeProfiles = env.getActiveProfiles();
        if (activeProfiles.length == 0) {
            return "No active profile found (default is being used)";
        } else {
            return "Active Profile: " + String.join(", ", activeProfiles);
        }
	}
	
	
}

