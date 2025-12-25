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
public class CustomerMongo {

	@Id
	private String id;
	private String name;
	private String email;
	@CreationTimestamp
	private LocalDateTime createDate;
	@UpdateTimestamp
	private LocalDateTime updateDate;
}
