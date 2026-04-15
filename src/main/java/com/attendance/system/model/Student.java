package com.attendance.system.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("STUDENT")
public class Student extends User {

	private String rollNo;
	private Integer currentSem;

	public String getRollNo() {
		return rollNo;
	}

	public void setRollNo(String rollNo) {
		this.rollNo = rollNo;
	}

	public Integer getCurrentSem() {
		return currentSem;
	}

	public void setCurrentSem(Integer currentSem) {
		this.currentSem = currentSem;
	}
}