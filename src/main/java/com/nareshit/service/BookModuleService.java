package com.nareshit.service;

import java.util.List;

import com.nareshit.entity.BookModule;

public interface BookModuleService {
	
	public BookModule saveBook( BookModule bookModule);
	
	public List<BookModule> getAllBooks();

	public BookModule getBookById(Long id);
}
