package com.nit.sj.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nit.sj.entity.UserRegister;


@Repository  //it is a optional
public interface UserRegisterRepo extends JpaRepository<UserRegister, Long>{

	public UserRegister findByEmail(String email);


	
	
}
