package com.example.actuator_demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Table(name="employee")
public class EmployeeEntity {
	
	
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id")
	private long emp_id;
	
	@Column(name="name")
	private String emp_name;
	
	@Column(name="address")
	private String emp_address;
}
