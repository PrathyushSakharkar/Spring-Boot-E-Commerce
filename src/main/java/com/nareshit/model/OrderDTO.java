package com.nareshit.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

	@NotNull
	@JsonProperty("customerId")
	private Long customerId;
	
	@NotNull
	@JsonProperty("title")
	private List<String> title;
	
}
