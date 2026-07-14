package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Employee {
   private Long id;
   private String name;
   private String email;
   private BigDecimal salary;
   public Long getId() {
	return id;
}
   public void setId(Long id) {
	this.id = id;
   }
   public String getName() {
	return name;
   }
   public void setName(String name) {
	this.name = name;
   }
   public String getEmail() {
	return email;
   }
   public void setEmail(String email) {
	this.email = email;
   }
   public BigDecimal getSalary() {
	return salary;
   }
   public void setSalary(BigDecimal salary) {
	this.salary = salary;
   }
   public LocalDate getJoinDate() {
	return joinDate;
   }
   public void setJoinDate(LocalDate joinDate) {
	this.joinDate = joinDate;
   }
   private LocalDate joinDate;
}
