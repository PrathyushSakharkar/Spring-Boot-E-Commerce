package com.nareshit.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nareshit.entity.UserRegister;




@Repository  //it is a optional
public interface UserRegisterRepo extends JpaRepository<UserRegister, Long>{

//	public UserRegisterDto2 findByNameId(Long id);
	
	UserRegister findByEmail(String email);
}