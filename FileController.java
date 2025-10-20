package com.nt.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nt.service.uploadFileService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
public class FileController {
	@Autowired
uploadFileService service;
	
	
	@PostMapping("/uploadFiles")
	@Operation(summary = "Add new file",description ="insert a new file into database")
	@ApiResponses({
		@ApiResponse(responseCode = "201",description = "file uploaded sucessfully"),
	     @ApiResponse(responseCode = "400",description = "Invalid file"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	})
public ResponseEntity<String>uploadfiles(@RequestParam MultipartFile file) throws IOException{
	String uploadFile = service.uploadFile(file);
	return ResponseEntity.ok(uploadFile);
}
	@PostMapping("/uploadMultiFiles")
	public ResponseEntity<List<String>> uploadFiles(@RequestParam MultipartFile[] files) {
	    List<String> responses = Arrays.stream(files)
	            .map(file -> {
	                try {
	                    return service.uploadFile(file); // call service for each file
	                } catch (Exception e) {
	                    return "File upload failed: " + file.getOriginalFilename() + " -> " + e.getMessage();
	                }
	            })
	            .collect(Collectors.toList());

	    return ResponseEntity.ok(responses);
	}
}