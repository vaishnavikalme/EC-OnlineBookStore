package com.nt.serviceImpl;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nt.Entity.FilesEntity;
import com.nt.Entity.UserRegister;
import com.nt.Repositary.FileRepo;
import com.nt.Repositary.UserRegisterRepo;
import com.nt.model.UserRequest;
import com.nt.model.UserRequestDto;
import com.nt.service.UserRegisterService;

@Service
public class UserRegisterServiceImpl implements UserRegisterService {
	private static final Logger Logger=LoggerFactory.getLogger(UserRegisterServiceImpl.class);
	@Autowired
private UserRegisterRepo userRegisterRepo;
@Autowired
private FileRepo fileRepo;
	
	/*@Override
	public String insertUserRegister(UserRegister userRegister) {
		System.out.print(userRegister);
		userRegisterRepo.save(userRegister);
		return "save successfully";
	}*/
    
	@Override
	public UserRegister insertUserRegister(UserRequestDto userRequestDto) {
		Logger.info("Register service layer calling or started");
		UserRegister user=new UserRegister();
		try {
		user.setFirstName(userRequestDto.getFirstName());
		user.setLastName(userRequestDto.getLastName());
		user.setEmail(userRequestDto.getEmail());
		user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
		user.setContactId(userRequestDto.getContactId());
		Logger.info("Register service layer calling or ended");
		userRegisterRepo.save(user);
	}catch(Exception e) {
		Logger.error("New user creation process failed in BookStore-DB:Exception:"+e.getMessage());
		e.printStackTrace();
	}
		return user;
	}
    
   @Override
	public UserRequest getUserRegisterDetails(Long id) {
	   Logger.info("Register service layer calling or started");
		 Optional<UserRegister> byId = userRegisterRepo.findById(id);
		UserRegister userRegister = byId.get();
		Logger.info("Register service layer calling or ended");
		return new UserRequest(userRegister.getFirstName(),userRegister.getLastName());
   }
	@Override
	public UserRegister checkUserDetails(UserRequestDto userRequestDto) {
		Logger.info("Register service layer calling or started");
		UserRegister findbyEmail=userRegisterRepo.findByEmail(userRequestDto.getEmail());
		if(findbyEmail!=null) {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_LOGIN_SUCESS\".");
			String decode=new String(Base64.getDecoder().decode(findbyEmail.getPassword()));
			if(decode.equals(userRequestDto.getPassword()));
		}
		Logger.info("Register service layer calling or ended");
		return findbyEmail;
	}

	@Override
	public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] file) {
		Logger.info("Register service layer calling or started");
		UserRegister user=new UserRegister();
		try {
		user.setFirstName(userRequestDto.getFirstName());
		user.setLastName(userRequestDto.getLastName());
		user.setEmail(userRequestDto.getEmail());
		user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
		user.setContactId(userRequestDto.getContactId());
		UserRegister register=userRegisterRepo.save(user);
		if(file!=null&&file.length>0) {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_FILE_UPLOAD_SUCESS\".");
			for(MultipartFile multipratfiles:file) {
				FilesEntity files=new FilesEntity();
				files.setFileName(multipratfiles.getOriginalFilename());
				files.setFiletype(multipratfiles.getContentType());
				files.setData(multipratfiles.getBytes());
				Logger.info("Register service layer calling or ended");
				FilesEntity entity=fileRepo.save(files);
				System.out.println(entity);
				
			}
			
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
		return user;
		
	}
    
	@Override
	 @Cacheable("UserRegister")
	public List<UserRegister> usersDetailData() {
		Logger.info("Register service layer calling or started");
		List<UserRegister> list=userRegisterRepo.findAll();
		Logger.info("Register service layer calling or ended");
		return list;
	}
	
	




	
}
