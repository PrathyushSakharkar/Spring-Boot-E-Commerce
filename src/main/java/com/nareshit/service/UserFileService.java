package com.nareshit.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

public interface UserFileService {
		
	public String addFile(MultipartFile file)throws IOException ;
	
}
