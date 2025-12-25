package com.nareshit.model;

import java.util.List;

import lombok.Data;

@Data
public class ErrorMessage {

	public ErrorMessage(Integer statueCode, String status, String message, List<?> list) {
		super();
		this.statueCode = statueCode;
		this.status = status;
		this.message = message;
		this.list = list;
	}
	private Integer statueCode;
	private String status;
	private String message;
	private List<?> list;
	
	
}
