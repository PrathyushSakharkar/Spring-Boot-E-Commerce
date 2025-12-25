package com.nareshit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.ManyToAny;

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
public class CartModule {

	public CartModule(int quantity, BookModule bookModule, Customer customer) {
	    this.quantity = quantity;
	    this.bookModule = bookModule;
	    this.customer = customer;
	    this.totalPrice = 0.0;
	}


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(name = "quantity")
	private int quantity;
	@Column(name = "totalPrice")
	private double totalPrice;
	
	@ManyToOne
	@JoinColumn(name = "book_id" , updatable = false)
	private BookModule bookModule;
	
	@ManyToOne
	@JoinColumn(name = "customer_id" , updatable = false)
	private Customer customer;
	
	@CreationTimestamp
	@Column(name = "createDate" , updatable = false) 
	private LocalDateTime createDate;
	
	
	@CreationTimestamp
	@Column(name = "updateDate")
	private LocalDateTime updateDate;
	
}
