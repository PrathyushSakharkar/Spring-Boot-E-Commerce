package com.nareshit.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@Table(name = "customer")
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(name ="name")
	private String name;
	@Column(name = "email")
	private String email;
	@Column(name = "prime",columnDefinition = "TINYINT(1)")
	private Boolean prime;
	
	@CreationTimestamp
	@Column(name = "createDate" , updatable = false) 
	private LocalDateTime createDate;
	
	
	@CreationTimestamp
	@Column(name = "updateDate")
	private LocalDateTime updateDate;
}
