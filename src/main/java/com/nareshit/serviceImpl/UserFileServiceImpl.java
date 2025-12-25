package com.nareshit.serviceImpl;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.entity.FileEntity;
import com.nareshit.repo.FileRepo;
import com.nareshit.service.UserFileService;

@Service
public class UserFileServiceImpl implements UserFileService{

	
	@Autowired
	private FileRepo fileRepo;
	
	@Override
	public String addFile(MultipartFile file) throws IOException {
		
		FileEntity fss = new FileEntity();
		fss.setFileName(file.getOriginalFilename());
		fss.setFileType(file.getContentType());
		fss.setData(file.getBytes());
		
		fileRepo.save(fss);
		
		return "File Successfully added";
	}

}
