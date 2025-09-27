package com.example.job_portal.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.job_portal.Enum.PaymentStatus;
import com.example.job_portal.Enum.PaymentType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class PaymentDTO {
	
	public Long id;
	public Long userId;
	public Long planId;
	public String transactionId;
	public BigDecimal amount;
	public String currency;
	@Enumerated(EnumType.STRING)
	public PaymentStatus paymentStatus;
	
	@Enumerated(EnumType.STRING)
	public PaymentType paymentType;
	
	public LocalDateTime paymentDate;
	
	public PaymentDTO() {}

	public PaymentDTO(Long id, Long userId, Long planId, String transactionId, BigDecimal amount, String currency,
			PaymentStatus paymentStatus, PaymentType paymentType, LocalDateTime paymentDate) {
		this.id = id;
		this.userId = userId;
		this.planId = planId;
		this.transactionId = transactionId;
		this.amount = amount;
		this.currency = currency;
		this.paymentStatus = paymentStatus;
		this.paymentType = paymentType;
		this.paymentDate = paymentDate;
	}
	
	
}
