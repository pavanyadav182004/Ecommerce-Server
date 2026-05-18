package com.example.E_commerce.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_commerce.entity.User;
import com.example.E_commerce.enums.SellerStatus;
import com.example.E_commerce.repository.UserRepository;

@RestController
public class AdminController {
	
	private final UserRepository userRepository;
	
	@PostMapping("/approve/{id}")
	public ResponseEntity<String> approveSeller(@PathVariable Long id)
	{
		User user=userRepository.findById(id).orElseThrow(()-> new RuntimeException("User Not Found"));
		
		if(user.getSellerStatus()== SellerStatus.APPROVED);
		userRepository.save(user);
		
		
		return ResponseEntity.ok("Seller role approved successfully.....");
		
	}

	public AdminController(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

}
