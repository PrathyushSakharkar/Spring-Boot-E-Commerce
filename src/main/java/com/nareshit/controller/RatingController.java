package com.nareshit.controller;

import java.net.HttpURLConnection;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nareshit.entity.RatingModule;
import com.nareshit.model.RatingDTO;
import com.nareshit.model.ResponseMessage;
import com.nareshit.service.RatingModuleService;
import com.nareshit.utility.Constants;


@RestController
public class RatingController {

	@Autowired RatingModuleService ratingModuleService; 
	
	@PostMapping("/rating")
	public ResponseEntity<ResponseMessage> giveRating(@RequestBody RatingDTO ratingDTO) {
		
		try {
			
				RatingModule rating =  ratingModuleService.giveRating(ratingDTO);
				
				if(rating != null) {
					return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Rating is given successfully", rating));
				}else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "Rating failed", rating));
				}
				
			
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error came"));

		}
		
		
	}
	
	@GetMapping("/getAllReviews")
	public ResponseEntity<ResponseMessage> getReview(){
		
		try {
			List<RatingModule> allReviews = ratingModuleService.getAllReviews();
			
			if(allReviews!=null) {
				return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Rating fetched successfully", allReviews));
			}else {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "Failed to fetch rating", allReviews));
			}
			
			
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error came"));

		}
	}
		
		@GetMapping("/getReviewById/{id}")
		public ResponseEntity<ResponseMessage> getReviewById(@PathVariable Long id){
			
			try {
					Optional<RatingModule> byId = ratingModuleService.getById(id);
				
				if(byId!=null) {
					return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Rating fetched successfully", byId));
				}else {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "Failed to fetch rating", byId));
				}
				
				
			}catch(Exception e) {
				e.printStackTrace();
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error came"));

			}
		
			
			} 
	
		@DeleteMapping("/deleteById/{id}")
		public ResponseEntity<ResponseMessage> deleteReview(@PathVariable Long id){
			
			try {
					String deleteById = ratingModuleService.deleteById(id);
					
					if(deleteById == "true") {
						return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED, Constants.SUCCESS, "Rating deleted successfully"));
					}else {
						return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_METHOD, Constants.FAILED, "Failed to delete rating"));
					}
			}catch(Exception e) {
				e.printStackTrace();
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILED, "internal server error came"));

			}
		}
}
	
	

