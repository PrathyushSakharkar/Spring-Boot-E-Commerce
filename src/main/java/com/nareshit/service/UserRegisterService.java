package com.nareshit.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.UserRegister;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;


public interface UserRegisterService {
	public UserRegister  insertUserRegister(UserRegisterDto userRegisterDto);
	
	public UserRequest getUserNameById(long id);
	
	public UserRegister findUserLogin(UserRegisterDto userRegisterDto);
	
	public UserRegister uploadMultiUserRegister(UserRegisterDto userRegisterDto , MultipartFile[] file);

	
	public List<UserRegister> getAllUserDetails();
}
