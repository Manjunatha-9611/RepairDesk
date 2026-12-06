package com.repairdesk.v1.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.repairdesk.v1.enums.WorkStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "repair_items")
public class RepairItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false)
	private String issueSource;
	
	@Column(nullable = false)
	private String issueDescription;
	
	private String recommendedAction;
	
	private Double estimatedTotalCost;
	
	private String customerDecision;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime decisionAt;
	
	
	private Double actualLabourCharge;
	
	@Enumerated(EnumType.STRING)
	private WorkStatus workStatus;
	
	@ManyToOne
	@JoinColumn(name = "repair_diagnosis_id")
	private RepairDiagnose repairDiagnose;
	
	@OneToMany(mappedBy = "repairItem")
	private List<RepairPartUsage> repairPartUsages;
}
