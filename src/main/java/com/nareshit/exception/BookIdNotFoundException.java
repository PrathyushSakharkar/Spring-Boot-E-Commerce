package com.nareshit.exception;

import com.nareshit.service.BookModuleService;

public class BookIdNotFoundException extends RuntimeException {

private static final long serialVersionUID = 1L;
	
	
	public BookIdNotFoundException(String msg) {
		super(msg);
	}
}
