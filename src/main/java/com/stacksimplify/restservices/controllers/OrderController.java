package com.stacksimplify.restservices.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stacksimplify.restservices.entities.Order;
import com.stacksimplify.restservices.entities.User;
import com.stacksimplify.restservices.exceptions.UserNotFoundException;
import com.stacksimplify.restservices.repository.OrderRepository;
import com.stacksimplify.restservices.repository.UserRepository;

@RestController
@RequestMapping("/users")
public class OrderController {
	
	@Autowired
	
	private UserRepository userRepository;
	
     @Autowired
	 private OrderRepository orderRepository;
	@GetMapping("/{userId}/orders")
	public List<Order> getAllOrders(@PathVariable Long userId) throws UserNotFoundException{
		
		Optional<User> userOptional = userRepository.findById(userId);
		
		if(!userOptional.isPresent()) {
			throw new UserNotFoundException("User Not Found");
		}
		
		return userOptional.get().getOrders();
		
	}
	
	
	@PostMapping("/{userId}/orders")
	public Order createOrder(@PathVariable Long userId, @RequestBody Order order)  throws UserNotFoundException{
		
		Optional<User> userOptional = userRepository.findById(userId);
		
		if(!userOptional.isPresent()) {
			throw new UserNotFoundException("User Not Found");
		}
		
		User user = userOptional.get();
		
		order.setUser(user);
		
		return orderRepository.save(order);
	}
	
	
	@GetMapping("/{userId}/orders/{orderId}")
	public Optional<Order> getOrderByOrderId(@PathVariable Long userId, @PathVariable Long orderId)  throws UserNotFoundException{
		
Optional<User> userOptional = userRepository.findById(userId);
		
		if(!userOptional.isPresent()) {
			throw new UserNotFoundException("User Not Found");
		}
		
		Optional<Order> orderOptional = orderRepository.findById(orderId);
		List<Order> orderList = userOptional.get().getOrders();
		if(orderList.contains(orderOptional.get())) {
			return orderOptional;
		}
	 
		 return null;
	}
	
	
	/*
	 * @GetMapping("/{userId}/orders/{orderId}") public Order getOrderByOrderId(
	 * 
	 * @PathVariable Long userId,
	 * 
	 * @PathVariable Long orderId) throws UserNotFoundException {
	 * 
	 * User user = userRepository.findById(userId) .orElseThrow(() -> new
	 * UserNotFoundException("User not found: " + userId));
	 * 
	 * return user.getOrders() .stream() .filter(order ->
	 * order.getOrderID().equals(orderId)) .findFirst() .orElseThrow(() -> new
	 * RuntimeException("Order " + orderId + " does not belong to user " + userId));
	 * }
	 */
}
