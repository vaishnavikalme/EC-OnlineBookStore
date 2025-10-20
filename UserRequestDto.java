package com.nt.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequestDto {
	
		 private long id;
		 private String FirstName;
		 private String LastName;
		 @NotBlank(message = "password cannot blank")
			@Schema(description = "Password",example = "enter the password")
			@Column(name = "Password")
		 private String Password;
		@NotBlank(message = "email cannot blank")
		@Schema(description = "Email",example = "enter the email")
		@Column(name = "Email")
		 private String Email;
		 private long ContactId;

}
