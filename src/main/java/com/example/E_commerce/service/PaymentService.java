package com.example.E_commerce.service;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.Payment;
import com.example.E_commerce.entity.User;
import com.example.E_commerce.enums.OrderStatus;
import com.example.E_commerce.enums.PaymentMode;
import com.example.E_commerce.enums.PaymentStatus;
import com.example.E_commerce.repository.OrderRepository;
import com.example.E_commerce.repository.PaymentRepository;
import com.example.E_commerce.repository.UserRepository;

@Service
public class PaymentService {
	
	private final UserRepository userRepository;
	private final OrderRepository orderRepository;
	private final PaymentRepository paymentRepository;
	
	
	public List<Payment> getAllPayments()
	{
		return paymentRepository.findAll();
	}
	
	public List<Payment> getMyPayment(Authentication auth)
	{
		User user=userRepository.findByEmail(auth.getName()).orElseThrow(()-> new RuntimeException("User not found"));
		return paymentRepository.findByOrderUser(user);
	}
	
	public Payment pay(Long orderid, PaymentMode paymentMode, Authentication auth)
	{
		String email=auth.getName();
		User user=userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("User not found"));
		
		Order order= orderRepository.findById(orderid).orElseThrow(()-> new RuntimeException("Order not found"));
		
		if(!order.getUser().getId().equals(order.getId()))
		{
			throw new RuntimeException("You can pay only for your own orders..");
		}
		
		if(order.getStatus()== OrderStatus.CANCELLED)
		{
			throw new RuntimeException("Cannot pay only for your own orders. ");
		}
		
		if(order.getStatus()==OrderStatus.PAID)
		{
			throw new RuntimeException("Order already paid");
		}
		
		order.setStatus(OrderStatus.PAID);
		orderRepository.save(order);
		
		Payment payment= new Payment();
		
		payment.setOrder(order);
		payment.setPeymentStatus(PaymentStatus.SUCCESS);
		payment.setPeymentMode(paymentMode);
	
		return paymentRepository.save(payment);
	}
	
	
	
	
//	cunstructor
	
	public PaymentService(UserRepository userRepository, OrderRepository orderRepositoery,
			PaymentRepository paymentRepository) {
		super();
		this.userRepository = userRepository;
		this.orderRepository = orderRepositoery;
		this.paymentRepository = paymentRepository;
	}
	
	

}
