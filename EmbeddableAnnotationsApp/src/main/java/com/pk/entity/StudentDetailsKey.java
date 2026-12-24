package com.pk.entity;

import java.io.Serializable;
import java.util.Objects;

public class StudentDetailsKey implements Serializable {

	private Integer rollNumber;
	
	private String section;
	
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
	@Override
	public int hashCode() {
		return Objects.hash(rollNumber, section);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StudentDetailsKey other = (StudentDetailsKey) obj;
		return Objects.equals(rollNumber, other.rollNumber) && Objects.equals(section, other.section);
	}
	
	
}
