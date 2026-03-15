package com.likhith.userservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.likhith.userservice.client.OrderClient;
import com.likhith.userservice.dto.UserRequest;
import com.likhith.userservice.model.UserEntity;
import com.likhith.userservice.repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;
  
    @Override
    public UserEntity createUser(UserRequest request) {
        log.info("Creating user with request: {}", request);

        UserEntity entity = new UserEntity();
        entity.setName(request.getName());
        entity.setEmail(request.getEmail()); 

        UserEntity savedEntity = userRepository.save(entity);
        log.info("User saved successfully with id: {}", savedEntity.getId());

        return savedEntity;
    }

    @Override
    public List<UserEntity> getUsers() {
        List<UserEntity> users = userRepository.findAll();
        log.info("Fetched {} users from database", users.size());
        
        return users;
    }

    @Override
    public UserEntity findUserById(Long id) {
        log.info("Searching for user with id: {}", id);

        UserEntity user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id));

        log.info("Found user: {}", user);
        
        return user;
    }
}