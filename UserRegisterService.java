package com.nt.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nt.Entity.UserRegister;
import com.nt.model.UserRequest;
import com.nt.model.UserRequestDto;

public interface UserRegisterService {
public UserRegister insertUserRegister(UserRequestDto userRequestDto);
public UserRegister checkUserDetails(UserRequestDto userRequestDto);
public  UserRequest getUserRegisterDetails(Long id);
public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto,MultipartFile[] files);
public List<UserRegister> usersDetailData();

}
