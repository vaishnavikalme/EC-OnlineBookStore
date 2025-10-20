package com.nt.service;

import java.io.IOException;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

public interface uploadFileService {
	public String  uploadFile(MultipartFile file) throws IOException;
//public String uploadFiles(MultipartFile[] files);
}
