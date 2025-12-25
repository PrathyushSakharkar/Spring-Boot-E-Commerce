package com.nareshit.entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class FileEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column(name = "fileName")
	private String fileName;
	
	@Column(name = "fileType")
	private String fileType;
	
	@Column(columnDefinition = "longblob")
	@Lob
	private byte[] data;
	
	@CreationTimestamp
	@Column(name = "createDate") 
	private LocalDateTime createDate;
	
	
	@CreationTimestamp
	@Column(name = "updateDate")
	private LocalDateTime updateDate;
	
}
