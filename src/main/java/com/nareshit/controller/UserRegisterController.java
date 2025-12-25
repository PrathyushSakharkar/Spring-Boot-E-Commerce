package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.nareshit.entity.UserRegister;
import com.nareshit.model.ResponseMessage;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;
import com.nareshit.service.UserRegisterService;
import com.nareshit.utility.Constants;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

//import com.sun.org.apache.bcel.internal.classfile.Constant;

@Tag(name = "UserRegisterController ",description = "UserRegister Regsiter and Login")
@RestController
public class UserRegisterController {
	
	private static final Logger logger = LoggerFactory.getLogger(UserRegisterController.class);
	
	@Autowired
	private UserRegisterService userRegisterService;
	
	
	
	@Operation(summary = "Create User Register",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user register successfully"),
     @ApiResponse(responseCode = "400",description = "user register failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	
	@PostMapping("/userregisters")
	public ResponseEntity<ResponseMessage> createUserRegister(@RequestBody UserRegisterDto userRegisterDto) {
		
		logger.info("Registration controller layer calling or started");
		
		try {
			if(userRegisterDto.getEmail()==null || userRegisterDto.getEmail().isEmpty() || userRegisterDto.getPassword().isEmpty() || userRegisterDto.getPassword()==null) {
				logger.debug("Recived userRegData: {} ",userRegisterDto);
		           logger.warn("missing email and password registration request"); 
		           logger.error("User Registration email or password missing : Bad reg data ");
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail & password can not be empty"));
				
			}
			
			UserRegister userRegister  = userRegisterService.insertUserRegister(userRegisterDto);
			
			if(userRegister != null) {
				logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_REGISTRATION_CREATION_SUCCESS\" .");    
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online ecommerce registration done successfully", userRegister));
			}
			else {
				logger.info("Message return eco-system = \"BOOKSTORE_ONLINE_REGISTRATION_CREATION_FAILED\" ."); 
	             logger.info("Registration controller layer calling completed");  
	             logger.warn("User Registration service return null : registration failed"); 
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "online ecommerce registration Failed ", userRegister));
			}
		}catch(Exception e) {
			logger.error("New user creation process failed in Bookstore-DB . Exception:" +e.getMessage());   
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
	
	
	}
	
	
	@Operation(summary = "get User Firstname and Lastname ",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user info fetched successfully"),
     @ApiResponse(responseCode = "400",description = "user info fetching failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	
	@GetMapping("/userregisters/{id}/name")
	public ResponseEntity<ResponseMessage> getUserName(@PathVariable long id){
		
	try {
		UserRequest user = userRegisterService.getUserNameById(id);
		
		if(user!= null) {
			return ResponseEntity.status(HttpStatus.OK).body(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "User name is retrived successfully", user));
		}
		else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "User name retriving is failed "));
		}
	}	catch(Exception e) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server faild "));
	}
		
		
	}
	
	@Operation(summary = "User Login",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "200",description = "user login successfully"),
     @ApiResponse(responseCode = "400",description = "user login failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@PostMapping("/userLogin")
	public ResponseEntity<ResponseMessage> getUserLogin(@RequestBody UserRegisterDto userRegisterDto){
		
		try {
			if(userRegisterDto.getEmail()==null || userRegisterDto.getEmail().isEmpty() || userRegisterDto.getPassword().isEmpty() || userRegisterDto.getPassword()==null) {
				
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "E-mail & password can not be empty"));
				
			}
			
			
			UserRegister userLoginDto = userRegisterService.findUserLogin(userRegisterDto);
			
			if(userLoginDto != null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "online ecommerce Login done successfully", userLoginDto));
			}
			else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "online ecommerce login Failed ", userLoginDto));
			}
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server faild "));
		}
		
		
		
	}
	
	
	@PostMapping(value ="/createUserRegisterUploadFiles" , consumes = "multipart/form-data")
	public ResponseEntity<ResponseMessage> createUserRegisterUploadFiles(@RequestPart("json") UserRegisterDto json , @RequestPart("file") MultipartFile[] file){
		
		try {
			//UserRegisterDto userRegisterDto = new ObjectMapper().readValue(json, UserRegisterDto.class);
		
			
			UserRegister user = userRegisterService.uploadMultiUserRegister(json, file);
			
			if(user!=null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Online E-Commerce registration is done", user));
			}else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "online ecommerce login Failed "));
			}
			
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server faild "));
		} 
		
		
	}
	
	@PostMapping("/allUserDetails")
	public List<UserRegister> getAllUserRegisterDetails(){
		
			List<UserRegister> allUserDetails = userRegisterService.getAllUserDetails();
			
		return allUserDetails;
		
	}
	
	@GetMapping("/getData")
	@CircuitBreaker(name = "showData" , fallbackMethod ="fallBack")
	public String showData() throws Exception{
		throw new Exception();
	}
	
	public String fallBack(Throwable th) {
		return "Payment Service is Unavailable for some time....";
	}
	
}
