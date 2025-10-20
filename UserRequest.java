package com.nt.model;

import jakarta.persistence.Column;
import lombok.Data;


@Data
public class UserRequest {
	public UserRequest(String firstName2, String lastName2) {
	}
	@Column(name = "FirstName")
	 private String FirstName;
	@Column(name = "LastName")
	 private String LastName;
	@Column(name = "Email")
	 private String Email;
}
