package com.nareshit.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatingDTO {

	private Long customerId;
	
	private Long BookId;
	
	private int rate;
	
	private String reviewTxt;
	
}
