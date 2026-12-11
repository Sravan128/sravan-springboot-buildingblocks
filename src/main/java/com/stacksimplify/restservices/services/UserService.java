package com.stacksimplify.restservices.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserExistsException;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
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
	
	public User createUser(User user) throws UserExistsException{
		
		User existingUser = userRepository.findByUserName(user.getUserName());
		
		if(existingUser!= null) {
			throw new UserExistsException("User already Exists in repository");
		}
		return userRepository.save(user);
	}
	
	//getUserById
	public Optional<User> getUserById(Long id) throws UserNotFoundException{
		Optional<User> user = userRepository.findById(id);
		
		if(!user.isPresent()) {
			throw new UserNotFoundException("User Not Found");
		}
		
		return user;
	}
	
	
	//updateUserById
	
	public User updateUserById(User user, Long id) throws UserNotFoundException{
		
Optional<User> optionalUser = userRepository.findById(id);
		
		if(!optionalUser.isPresent()) {
			throw new UserNotFoundException("User Not Found");
		}
		user.setId(id);
		return userRepository.save(user);
	}
	
	
	public void deleteUserById(Long id)  {
Optional<User> user = userRepository.findById(id);
		
		if(!user.isPresent()) {
			throw new ResponseStatusException( HttpStatus.BAD_REQUEST,"User Not Found");
		}
		
		userRepository.deleteById(id);
	}
	
	//By UserName
	public User getUserByUserName(String userName) {
		return userRepository.findByUserName(userName);
	}

}
