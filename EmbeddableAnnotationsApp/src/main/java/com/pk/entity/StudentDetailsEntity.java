package com.pk.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "TBL_STUDENT_DETAILS_TEST")
//@IdClass(value = StudentDetailsEntity.class) //or remove value keyword, it's already default
@IdClass(StudentDetailsKey.class)
public class StudentDetailsEntity {

	@Id
	@Column(name = "ROLLNO")
	 private Integer rollNumber;
	
	@Id							//here we have used 2 @Id, it's possible only due to @IdClass annotation
	@Column(name = "SECTION")
	private String section;
	
	private String course;
	
	private Double fees;

	public Integer getRollNumber() {
		return rollNumber;
	}

	public void setRollNumber(Integer rollNumber) {
		this.rollNumber = rollNumber;
	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public Double getFees() {
		return fees;
	}

	public void setFees(Double fees) {
		this.fees = fees;
	}
	
	
	
}


