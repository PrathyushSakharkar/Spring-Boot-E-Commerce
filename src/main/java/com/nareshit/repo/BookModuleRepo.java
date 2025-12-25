package com.nareshit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nareshit.entity.BookModule;

public interface BookModuleRepo extends JpaRepository<BookModule, Long> {
	 BookModule findByTitle(String title);
}
