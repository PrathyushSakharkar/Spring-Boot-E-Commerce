package com.nareshit.serviceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.FileEntity;
import com.nareshit.entity.UserRegister;
import com.nareshit.entity.mongoDB.UserRegisterMongo;
import com.nareshit.model.UserRegisterDto;
import com.nareshit.model.UserRequest;
import com.nareshit.repo.FileRepo;
import com.nareshit.repo.UserRegisterRepo;
import com.nareshit.service.UserRegisterService;

@Service
public class UserRegisterServiceImpl implements UserRegisterService{

	@Autowired
    private final FileRepo fileRepo;

	@Autowired
	private UserRegisterRepo userRegisterRepo;
	
	


    UserRegisterServiceImpl(FileRepo fileRepo) {
        this.fileRepo = fileRepo;
    }
	
	
	@Override
	public UserRegister insertUserRegister(UserRegisterDto userRegisterDto) {
		
		UserRegister user = new UserRegister();
		UserRegisterMongo userMongo = new UserRegisterMongo();
		
		try {
			user.setFirstname(userRegisterDto.getFirstname());
			user.setLastname(userRegisterDto.getLastname());
			user.setContactId(userRegisterDto.getContactId());
			user.setPassword(Base64.getEncoder().encodeToString(userRegisterDto.getPassword().getBytes()));
			user.setEmail(userRegisterDto.getEmail());
			
			userRegisterRepo.save(user);
			
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return user;
		
	}


	@Override
	public UserRequest getUserNameById(long id) {
		Optional<UserRegister> byId = userRegisterRepo.findById(id);
		
		UserRegister userRegister = byId.get();
		
		return new UserRequest(userRegister.getFirstname() , userRegister.getLastname() , userRegister.getEmail());
	}


	@Override
	public UserRegister findUserLogin(UserRegisterDto userRegisterDto) {
		
		
		UserRegister findByEmail = userRegisterRepo.findByEmail(userRegisterDto.getEmail());
		
		if( findByEmail != null) {
			String decode = new String(Base64.getDecoder().decode(userRegisterDto.getPassword().getBytes()));
			
			if(decode.equals(findByEmail.getPassword())) {
				return findByEmail;
			}
		}
		return findByEmail;
			
	}


	@Override
	public UserRegister uploadMultiUserRegister(UserRegisterDto userRegisterDto, MultipartFile[] files) {
UserRegister user = new UserRegister();
		
		try {
			user.setFirstname(userRegisterDto.getFirstname());
			user.setLastname(userRegisterDto.getLastname());
			user.setContactId(userRegisterDto.getContactId());
			user.setPassword(Base64.getEncoder().encodeToString(userRegisterDto.getPassword().getBytes()));
			user.setEmail(userRegisterDto.getEmail());
			userRegisterRepo.save(user);
		
			if(files!=null && files.length>0) {
				for (MultipartFile file : files) {
					FileEntity fss = new FileEntity();
					fss.setFileName(file.getOriginalFilename());
					fss.setFileType(file.getContentType());
					fss.setData(file.getBytes());
					
					fileRepo.save(fss);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return user;
	}

	
	@Override
//	@Cacheable("userList")
	public List<UserRegister> getAllUserDetails() {
			List<UserRegister> list = userRegisterRepo.findAll();
			System.out.println("Get all user method is used");
			return list;
	}

	
}
