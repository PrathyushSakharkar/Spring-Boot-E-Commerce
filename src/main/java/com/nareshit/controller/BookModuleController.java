package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.BookModule;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.BookModuleService;
import com.nareshit.utility.Constants;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class BookModuleController {

	@Autowired
	private BookModuleService bookModuleService;
	
	@Operation(summary = "Create User Custmers",description = "e commerece online books store  register the users")
    @ApiResponses({
     @ApiResponse(responseCode = "201",description = "user books saved successfully"),
     @ApiResponse(responseCode = "400",description = "user books saved failure"),
     @ApiResponse(responseCode = "500",description = "Internal server error")
     })
	@PostMapping("/saveBook")
	public ResponseEntity<ResponseMessage> addNewBook(@RequestBody BookModule bookModule){
		
		try {
			
				if(bookModule.getName()==null || bookModule.getName().isEmpty() || bookModule.getTitle()==null || bookModule.getName().isEmpty()) {
					return  ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED , "failed to enter the book info"));
				}
				
				BookModule saveBook = bookModuleService.saveBook(bookModule);
			
				if(saveBook!=null) {
					return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Book info is added to the database", saveBook));
				}else {
					return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "failed to enter the book info"));
				}
				
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "failed to enter the book info"));
		
		}
	
	}
	
	@GetMapping("/getAllBooks")
	public ResponseEntity<ResponseMessage> getAllBooksDetails(){
			
		try {
			List<BookModule> allBooks = bookModuleService.getAllBooks();
			
			if(allBooks!=null) {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Book info is displayed", allBooks));
			}else {
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "failed to display book info"));
			}
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
			
	} 
	
	@GetMapping("/getBookFromId")
	public ResponseEntity<ResponseMessage> getBookById(@RequestParam Long id){
	
		try {
				BookModule bookById = bookModuleService.getBookById(id);
			
				if(bookById != null) {
					return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_OK, Constants.SUCCESS, "custmer Book Id getting successfully", bookById));
				}else {
					return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, Constants.FAILED, "custmer Book Id getting  failed" ));
				}
		}catch(Exception e) {
			return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "Internal server error"));
		}
		
	}
	
}
