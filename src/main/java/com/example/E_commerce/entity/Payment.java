package com.example.E_commerce.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.example.E_commerce.enums.PaymentMode;
import com.example.E_commerce.enums.PaymentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Payment {

	@Id
	@GeneratedValue
	private Long id;
	
	@OneToOne
	@JoinColumn(name="order_id", nullable=false, unique=true)
	@JsonIgnore
	private Order order;
	
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
    private PaymentMode peymentMode;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
    private PaymentStatus peymentStatus;
	
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@UpdateTimestamp
	private LocalDateTime updatedAt;

	public Payment() {
		super();
	}

	

	public Payment(Long id, Order order, PaymentMode peymentMode, PaymentStatus peymentStatus, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		super();
		this.id = id;
		this.order = order;
		this.peymentMode = peymentMode;
		this.peymentStatus = peymentStatus;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public PaymentStatus getPeymentStatus() {
		return peymentStatus;
	}

	public void setPeymentStatus(PaymentStatus peymentStatus) {
		this.peymentStatus = peymentStatus;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public PaymentMode getPeymentMode() {
		return peymentMode;
	}

	public void setPeymentMode(PaymentMode peymentMode) {
		this.peymentMode = peymentMode;
	}
	
}
