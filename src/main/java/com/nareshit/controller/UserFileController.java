package com.nareshit.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.nareshit.service.UserFileService;

@Controller
public class UserFileController {

	@Autowired
	private  UserFileService userFileService;
	
	@PostMapping("/uploadFileApi")
	public ResponseEntity<String> uploadFile(@RequestParam MultipartFile file) throws IOException{
		
		String response = userFileService.addFile(file);
		
		return ResponseEntity.ok(response);
	}
	
	@PostMapping("/uploadMultiFileApi")
	public ResponseEntity<List<Object>> uploadMultiFile(@RequestParam MultipartFile[] file){
	
		List<Object> list = Arrays.stream(file).map(s -> {
			
			try {
					return userFileService.addFile(s);
			}
			catch(Exception e){
				return " failed to add file";
			}
		}).collect(Collectors.toList());
			
		return ResponseEntity.ok(list);
	}
	
	
}
