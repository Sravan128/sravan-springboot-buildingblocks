package com.stacksimplify.restservices.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.util.UriComponentsBuilder;

import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserExistsException;
import com.stacksimplify.restservices.exceptions.UserNameNotFoundException;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
import com.stacksimplify.restservices.services.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;


//Controller

@RestController
@Validated
@RequestMapping("/users")
@Tag(name = "User Management", description = "REST endpoints for managing users")
public class UserController {
	
	@Autowired
	private UserService userService;
	
	//getAllUsers
	 
	@GetMapping
	@Operation(summary = "Get all users")
		public List<User> getAllUsers(){
			return userService.getAllUsers();
		}
	
	
	// Create USer Method
	//@RequestBody Annotation
	//@PostMapping Annotation
	@PostMapping
	@Operation(summary = "Create a new user")
	public ResponseEntity<Void> createUser(@Valid @RequestBody User user, UriComponentsBuilder builder) {
		try {
			 userService.createUser(user);
			HttpHeaders headers = new HttpHeaders();
			headers.setLocation(builder.path("/users/{id}").buildAndExpand(user.getId()).toUri());
			return new ResponseEntity<Void>(headers , HttpStatus.CREATED);
		}catch(UserExistsException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
		}
		
	}
	
	@GetMapping("/{id}")
	@Operation(summary = "Get a user by ID")
	public Optional<User> getUserById(
			@Parameter(description = "Unique ID of the user", example = "101") @PathVariable @Min(1) Long id) {
		
		try {
			return userService.getUserById(id);
			
		} catch(UserNotFoundException ex) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, ex.getMessage());
		}
		
	}
	
	
	@PutMapping("/{id}")
	@Operation(summary = "Update an existing user")
	public User updateUserById(@RequestBody User user,
			@Parameter(description = "Unique ID of the user", example = "101") @PathVariable Long id) {
		try {
			return userService.updateUserById(user, id);
		} catch(UserNotFoundException ex) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage());
		}
		
	}
	

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete a user by ID")
	public void deleteUserbyid(
			@Parameter(description = "Unique ID of the user", example = "101") @PathVariable Long id) {
		 userService.deleteUserById(id);
	}
	
	
	@GetMapping("/byUsername/{userName}")
	@Operation(summary = "Get a user by username")
	public User getUserByUserName(
			@Parameter(description = "Username of the user", example = "kreddy") @PathVariable String userName) throws UserNameNotFoundException {
		User user= userService.getUserByUserName(userName);
		if(user == null) {
			throw new UserNameNotFoundException("UserName " + userName+ " Not found in the DB ");
		}
		return user;
	}
}
