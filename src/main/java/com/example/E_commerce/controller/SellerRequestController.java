package com.example.E_commerce.controller;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_commerce.entity.User;
import com.example.E_commerce.enums.SellerStatus;
import com.example.E_commerce.repository.UserRepository;

@RestController
@RequestMapping("/api/seller")
public class SellerRequestController {
	
	private final UserRepository userRepository;
	
	@PostMapping("/request")
	public String requestSeller(Authentication auth)
	{
		String email= auth.getName();
		User user= userRepository.findByEmail(email).orElseThrow(null);
		user.setSellerStatus(SellerStatus.REQUESTED);
		userRepository.save(user);
		
		return "Seller request sent to admin";
	}

	public SellerRequestController(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	
}
