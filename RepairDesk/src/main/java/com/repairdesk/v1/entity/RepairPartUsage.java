package com.repairdesk.v1.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.repairdesk.v1.enums.WorkStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
public class RepairPartUsage {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private Integer quantity;
	
	private Double unitPriceAtUse;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime usedAt;
	
	@ManyToOne
	@JoinColumn(name = "repair_item_id")
	private RepairItem repairItem;
	
	@ManyToOne
	@JoinColumn(name = "part_id")
	private SparePart sparePart;
}
