package com.nit.sj.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserRequest {
	
	private String firstName;
	private String lastName;
	private String email;

}
