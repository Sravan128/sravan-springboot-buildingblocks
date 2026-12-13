package com.stacksimplify.restservices.controllers;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stacksimplify.restservices.dtos.UserDtoV1;
import com.stacksimplify.restservices.dtos.UserDtoV2;
import com.stacksimplify.restservices.dtos.UserMmDto;
import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
import com.stacksimplify.restservices.services.UserService;

import jakarta.validation.constraints.Min;

@RestController
@RequestMapping("/versioning/media/users")
public class UserMediaTypeVersioningController {
	
	
	@Autowired
	private UserService userService;
	
	@Autowired 
	private ModelMapper modelMapper;
	
	@GetMapping(value =  "/{id}", produces="application/vnd.stacksimplify.app-v1+json")
	public UserDtoV1  getUserById(@PathVariable  @Min(1)Long id) throws UserNotFoundException{
		
		Optional<User> userOptional =  userService.getUserById(id);
		
		if(!userOptional.isPresent()) {
			throw new UserNotFoundException("User NOT Found");
		}
		
		User user = userOptional.get();
		
		UserDtoV1 userDtov1 = modelMapper.map(user, UserDtoV1.class);
		
	     return userDtov1;
	
	}
	
	
	@GetMapping(value =  "/{id}", produces="application/vnd.stacksimplify.app-v2+json")
	public UserDtoV2  getUserById2(@PathVariable  @Min(1)Long id) throws UserNotFoundException{
		
		Optional<User> userOptional =  userService.getUserById(id);
		
		if(!userOptional.isPresent()) {
			throw new UserNotFoundException("User NOT Found");
		}
		
		User user = userOptional.get();
		
		UserDtoV2 userDtov2 = modelMapper.map(user, UserDtoV2.class);
		
	     return userDtov2;
	
	}

}
