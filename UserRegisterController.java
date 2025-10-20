package com.nt.controller;

import java.net.HttpURLConnection;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nt.Entity.UserRegister;
import com.nt.constant.constant;
import com.nt.model.ResponseMessage;
import com.nt.model.UserRequest;
import com.nt.model.UserRequestDto;
import com.nt.service.UserRegisterService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;


@Tag(name= "UserRegisterController",description= "UserRegister register and Login")
@RestController
public class UserRegisterController {
	@Autowired
private UserRegisterService userRegisterService;
	private static final Logger Logger=LoggerFactory.getLogger(UserRegisterController.class);
	
	@Operation(summary = "Create User Register",description ="e commerce online books store register the users")
	@ApiResponses({
		@ApiResponse(responseCode = "201",description = "user register successfully"),
	     @ApiResponse(responseCode = "400",description = "user register failure"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	})
	@PostMapping("/userRegister")
	public ResponseEntity<ResponseMessage> createUserRegister(@RequestBody UserRequestDto userRequestDto) {
		Logger.info("Registration controller later calling or started");
		try {
		//System.out.println(userRegister);
		if(userRequestDto.getEmail()==null ||userRequestDto.getEmail().isEmpty()||userRequestDto.getPassword()==null || userRequestDto.getPassword().isEmpty()) {
			Logger.debug("Received userData:{}",userRequestDto);
			Logger.warn("Missing email and password:Bad reg data");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST, constant.FAILED, "Email and password cannot be empty"));
		}
			UserRegister userRegister=userRegisterService.insertUserRegister(userRequestDto);
	if(userRegister!=null) {
		Logger.info("Message Return eco-system=\"BookStore_ONLINE_REGISTRATION_CREATION_SUCESS\".");
	return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"online BookStoreRegisteration successfull", userRegister));
	}
else {
	Logger.info("Message Return eco-system=\"BookStore_ONLINE_REGISTRATION_CREATION_FAILED\".");
	Logger.info("Registration controller layer calling completed");
	Logger.warn("User Registration service return null:registeration failed");
	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"online BookStoreRegistration failed", userRegister));
}}catch(Exception e) {
	Logger.error("User registration creation process failed in BppkStore-DB .Exception"+e.getMessage());
	return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"Internal Server Error"));
}
	}
	
	@Operation(summary = "Create User Register",description ="e commerce online books store register the users")
	@ApiResponses({
		@ApiResponse(responseCode = "200",description = "user Login successfully"),
	     @ApiResponse(responseCode = "400",description = "user register failure"),
	     @ApiResponse(responseCode = "500",description = "Internal server error")
	})
	@PostMapping("/userLogin")
	public ResponseEntity<ResponseMessage>checkLogin(@RequestBody UserRequestDto userRequestDto){
		Logger.info("Registration controller later calling or started");
		try {
			if(userRequestDto.getEmail()==null || userRequestDto.getEmail().isEmpty()||userRequestDto.getPassword()==null||userRequestDto.getPassword().isEmpty()) {
				Logger.debug("Received userData:{}",userRequestDto);
				Logger.warn("Missing email and password:Bad reg data");
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"usename and passwork cannot be empty"));
			}
			UserRegister checkUserDetails=userRegisterService.checkUserDetails(userRequestDto);
			if(checkUserDetails!=null) {
				Logger.info("Message Return eco-system=\"BookStore_ONLINE_LOGIN_SUCESS\".");
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_ACCEPTED,constant.SUCCESS,"User Login Successfully",checkUserDetails));
			}
			else {
				Logger.info("Message Return eco-system=\"BookStore_ONLINE_LOGIN_FAILED\".");
				Logger.info("Registration controller layer calling completed");
				Logger.warn("User Login service return null:login failed");
				return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_ACCEPTED,constant.FAILED,"Invalid credential...!"));
			}
		}catch(Exception e) {
			Logger.error("User Login process failed in BppkStore-DB .Exception"+e.getMessage());
		  e.printStackTrace();
		}
		return ResponseEntity.ok(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"Internal server error"));
	}
	
	@GetMapping("/getuserbyid")
public  UserRequest getUserById(@PathVariable Long id) {
		Logger.info("registration controller later calling or started");
	UserRequest registerDetails=userRegisterService.getUserRegisterDetails(id);
	Logger.info("registration controller later calling or ended");
	return registerDetails;
}
@PostMapping("/userRegisterUploadMulti")
public ResponseEntity<ResponseMessage>createUserRegisterUploadFiles(@RequestParam String jsonData,@RequestParam MultipartFile[] files){
	Logger.info("Registration controller later calling or started");
	try {
		UserRequestDto userRequestDto=new ObjectMapper().readValue(jsonData,UserRequestDto.class);
		UserRegister userRegister = userRegisterService.uploadMultiUserRegister(userRequestDto, files);
		if(userRegister!=null) {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_FILE_UPLOAD_SUCESS\".");
			return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseMessage(HttpURLConnection.HTTP_CREATED,constant.SUCCESS,"Online ook store svae successfully",userRegister));
		}else {
			Logger.info("Message Return eco-system=\"BookStore_ONLINE_FILE_UPLOAD_FAILED\".");
			Logger.info("Registration controller layer calling completed");
			Logger.warn("file upload service return null:login failed");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ResponseMessage(HttpURLConnection.HTTP_BAD_REQUEST,constant.FAILED,"Use register failed"));
		}
	}catch(Exception e) {
		Logger.error("file upload process failed in BppkStore-DB .Exception"+e.getMessage());
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ResponseMessage(HttpURLConnection.HTTP_INTERNAL_ERROR,constant.FAILED,"Internal Server Error"));
	}
}
@GetMapping("/userDetailsData")
public List<UserRegister> getAllUsers() {
	Logger.info("Registration controller later calling or started");
	List<UserRegister> userRegister=userRegisterService.usersDetailData();
	System.err.println("Retrieve from the database....");
	Logger.info("Registration controller layer calling ended");
	return userRegister;
}
}
