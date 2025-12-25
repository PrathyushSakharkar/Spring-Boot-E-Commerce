package com.nareshit.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nareshit.entity.BookModule;
import com.nareshit.entity.mongoDB.BookModuleMongo;
import com.nareshit.repo.BookModuleRepo;
import com.nareshit.service.BookModuleService;

@Service
public class BookModuleServiceImpl implements BookModuleService {

	@Autowired
	private BookModuleRepo bookModuleRepo;
	
	
	
	@Override
	public BookModule saveBook(BookModule bookModule) {
		
		BookModule module = bookModuleRepo.save(bookModule);
		
		BookModuleMongo bookModuleMongo = new BookModuleMongo();
		bookModuleMongo.setName(bookModule.getName());
		bookModuleMongo.setAuthor(bookModule.getAuthor());
		bookModuleMongo.setTitle(bookModule.getTitle());
		
//		bookModuleRepoMongo.save(bookModuleMongo);

		
		return module;
	}

	@Override
	@Cacheable(value = "getAllBooks")
	public List<BookModule> getAllBooks() {
			List<BookModule> allBooks = bookModuleRepo.findAll();
			System.out.println("service method");
		return allBooks;
	}

	@Override
	public BookModule getBookById(Long id) {
			Optional<BookModule> byId = bookModuleRepo.findById(id);
		return byId.get() ;
	}

}
