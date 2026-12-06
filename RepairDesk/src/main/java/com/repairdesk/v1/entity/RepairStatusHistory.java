package com.repairdesk.v1.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.repairdesk.v1.enums.RepairStatus;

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
public class RepairStatusHistory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Enumerated(EnumType.STRING)
	private RepairStatus newStatus;
	
	private String remarks;
	
	@CreationTimestamp
	private LocalDateTime changedAt;
	
	@ManyToOne
	@JoinColumn(name = "repair_id")
	private RepairRequest repairRequest;
}
