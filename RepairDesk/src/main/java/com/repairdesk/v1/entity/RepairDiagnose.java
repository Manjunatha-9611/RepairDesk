package com.repairdesk.v1.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "repair_diagnoses")
public class RepairDiagnose {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(nullable = false)
	private String diagnosisNotes;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime diagnosedAt;
	
	@ManyToOne
	@JoinColumn(name = "repair_request_id")
	private RepairRequest repairRequest;
	
	@OneToMany(mappedBy = "repairDiagnose")
	private List<RepairItem> repairItems;

}
