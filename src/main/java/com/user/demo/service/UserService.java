package com.user.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.user.demo.Entity.User;
import com.user.demo.Repo.UserRepo;

@Service

public class UserService {

	
	@Autowired
	private UserRepo Ur;
	
	public List<User> getAllUser(){
		return Ur.findAll();
	}
	
	public User saveUser(User us) {
		return Ur.save(us);
	}
}
