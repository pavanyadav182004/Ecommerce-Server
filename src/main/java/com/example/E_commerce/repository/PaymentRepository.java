package com.example.E_commerce.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.E_commerce.entity.Payment;
import com.example.E_commerce.entity.User;

@Repository
public interface PaymentRepository  extends JpaRepository<Payment, Long>{
	Optional<Payment> findById(Long orderid);
	
	List<Payment> findByOrderUser(User user);

}
