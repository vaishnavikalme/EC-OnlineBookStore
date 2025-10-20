package com.nt.Repositary;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nt.Entity.UserRegister;
import com.nt.model.UserRequest;
@Repository
public interface UserRegisterRepo extends JpaRepository<UserRegister, Long>{

	UserRegister findByEmail(String Email);

	

}
