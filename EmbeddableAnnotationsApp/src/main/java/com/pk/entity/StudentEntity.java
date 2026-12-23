package com.pk.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_STUDENTS")
public class StudentEntity {
	
	@EmbeddedId
	private StudentCompsiteKey compsiteKey;
	
	@Column(name = "SNAME")
	private String studentName;
	
	private Double marks;

	public StudentCompsiteKey getCompsiteKey() {
		return compsiteKey;
	}

	public void setCompsiteKey(StudentCompsiteKey compsiteKey) {
		this.compsiteKey = compsiteKey;
	}

	public String getStudentName() {
		return studentName;
	}

	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}

	public Double getMarks() {
		return marks;
	}

	public void setMarks(Double marks) {
		this.marks = marks;
	}
}
