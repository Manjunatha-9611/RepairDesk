package com.repairdesk.v1.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.repairdesk.v1.enums.PaymentMethod;
import com.repairdesk.v1.enums.PaymentStatus;
import com.repairdesk.v1.enums.RepairStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Payment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private Double amount;
	
	@Enumerated(EnumType.STRING)
	private PaymentMethod paymentMethod;
	
	@Enumerated(EnumType.STRING)
	private PaymentStatus paymentStatus;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime paymentDate;
	
	@ManyToOne
	@JoinColumn(name = "repair_id")
	private RepairRequest repairRequest;
}
