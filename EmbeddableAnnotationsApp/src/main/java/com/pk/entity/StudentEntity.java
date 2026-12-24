package com.pk.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_STUDENTS")
public class StudentEntity {
	
	@EmbeddedId			//@EmbeddedId is specifically used for a composite primary key.
	private StudentCompsiteKey compsiteKey;
	
	@Column(name = "SNAME")
	private String studentName;
	
	private Double marks;
	
	@Embedded			//@Embedded is used to embed a reusable Java object into an entity, but that object is not the entity's primary key.
	public Address address;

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

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}


	
}
