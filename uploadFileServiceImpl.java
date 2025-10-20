package com.nt.serviceImpl;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nt.Entity.FilesEntity;
import com.nt.Repositary.FileRepo;
import com.nt.service.uploadFileService;
@Service
public class uploadFileServiceImpl implements uploadFileService {
@Autowired
	private FileRepo fileRepo;
	@Override
	public String uploadFile(MultipartFile file) throws IOException {
		FilesEntity files=new FilesEntity();
		files.setFileName(file.getOriginalFilename());
		files.setFiletype(file.getContentType());
		files.setData(file.getBytes());
		fileRepo.save(files);
		return "files inserted successfuly :"+file.getOriginalFilename();
	}
	
	

}
