package com.example.E_commerce.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.E_commerce.entity.Order;
import com.example.E_commerce.entity.User;

@Repository
public interface OrderRepository extends JpaRepository <Order, Long> {
	List<Order> findByUser(User user);

}
