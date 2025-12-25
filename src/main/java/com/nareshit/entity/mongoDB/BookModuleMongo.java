package com.nareshit.entity.mongoDB;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookModuleMongo {

	@Id
	
	private String id;
	
	
	private String name;
	
	
	private String author;
	

	private String title;
	
	@CreationTimestamp

	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	
	private LocalDateTime updateDate;
}
