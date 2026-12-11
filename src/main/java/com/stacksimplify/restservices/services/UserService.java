package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.repository.UserRepository;

//Service
@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	
	//getAllUsers
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	public User createUser(User user) {
		return userRepository.save(user);
	}
	
	//getUserById
	public Optional<User> getUserById(Long id) {
		return userRepository.findById(id);
	}
	
	
	//updateUserById
	
	public User updateUserById(User user, Long id) {
		user.setId(id);
		return userRepository.save(user);
	}
	
	
	public void deleteUserById(Long id) {
		if(userRepository.findById(id).isPresent()) {
			userRepository.deleteById(id);
		}
	}
	
	//By UserName
	public User getUserByUserName(String userName) {
		return userRepository.findByUserName(userName);
	}

}
