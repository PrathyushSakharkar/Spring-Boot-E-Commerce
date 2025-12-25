package com.nareshit.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatingModule {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "rating")
	private int rate;
	
	@Column(name = "reviewTxt")
	private String reviewTxt;
	
	@ManyToOne
	@JoinColumn(name = "book_id" , updatable = false)
	private BookModule bookModule;
	@JoinColumn(name = "customer_id" , updatable = false)
	@ManyToOne
	private Customer customer;
}
