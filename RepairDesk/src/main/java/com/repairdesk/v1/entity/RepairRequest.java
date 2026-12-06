package com.repairdesk.v1.entity;

import java.util.List;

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
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RepairRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(unique = true)
	private String repairReference;
	
	private String physicalCondition;
	
	private String accessoriesRecevied;
	
	@Enumerated(EnumType.STRING)
	private RepairStatus currentStatus;
	
	@ManyToOne
	@JoinColumn(name = "device_id")
	private Device device;
	
	@ManyToOne
	@JoinColumn(name = "assigned_technician_id")
	private Employee employee;
	
	@OneToMany(mappedBy = "repairRequest")
	private List<RepairStatusHistory> statusHistory;
	
	@OneToMany(mappedBy = "repairRequest")
	private List<Payment> payments;
	
	@OneToMany(mappedBy = "repairRequest")
	private List<ReportedIssue> reportedIssues;
	
	@OneToMany(mappedBy = "repairRequest")
	private List<RepairDiagnose> repairDiagnose;
	
	
}
