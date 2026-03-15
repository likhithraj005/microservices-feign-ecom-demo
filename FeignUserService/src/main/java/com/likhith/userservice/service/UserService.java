package com.likhith.userservice.service;

import java.util.List;

import com.likhith.userservice.dto.UserRequest;
import com.likhith.userservice.model.UserEntity;

public interface UserService {

	UserEntity createUser(UserRequest userRequest);
	
	List<UserEntity> getUsers();
	
	UserEntity findUserById(Long id);
}
