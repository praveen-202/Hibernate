package com.pk.client;

import com.pk.dao.StudentDAO;
import com.pk.dao.impl.StudentDAOImpl;
import com.pk.entity.Address;
import com.pk.entity.StudentCompsiteKey;
import com.pk.entity.StudentDetailsEntity;
import com.pk.entity.StudentDetailsKey;
import com.pk.entity.StudentEntity;

import jakarta.persistence.IdClass;

public class Tester {

	public static void main(String[] args) {

		StudentDAO dao = new StudentDAOImpl();

		/*
		 * save a student entity---------
		 */
		//		StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
		//		compsiteKey.setRollNumber(101);
		//		compsiteKey.setSection("A");
		//		
		//		StudentEntity entity = new StudentEntity();
		//		entity.setCompsiteKey(compsiteKey);
		//		entity.setStudentName("Mohan");
		//		entity.setMarks(498.0);

		// next student
		/*
		 * StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
		 * compsiteKey.setRollNumber(101);//same rollno
		 * compsiteKey.setSection("B");//diff. section
		 * 
		 * StudentEntity entity = new StudentEntity();
		 * entity.setCompsiteKey(compsiteKey); entity.setStudentName("Sohan");
		 * entity.setMarks(398.0);
		 * 
		 * dao.saveStudent(entity);
		 * 
		 */

		/*
		 * fetch student entity-------------
		 */

		/*
		 * StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
		 * compsiteKey.setRollNumber(101); compsiteKey.setSection("C");
		 * 
		 * StudentEntity student = dao.fetchStudent(compsiteKey);
		 * System.out.println("Student Name: "+student.getStudentName());
		 * System.out.println("Student Marks: "+student.getMarks());
		 * System.out.println("Student Section: "+compsiteKey.getSection());
		 * System.out.println("Student Address: "+student.address);
		 */

		/*
		 * save a student entity---------===================================
		 */

//		StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
//		compsiteKey.setRollNumber(101);
//		compsiteKey.setSection("D");


//		Address address = new Address();
//		address.setCity("Ramgarh");
//		address.setPinCode(829110);
//		address.setState("Jharkhand");
//
//		StudentEntity entity = new StudentEntity();
//		entity.setCompsiteKey(compsiteKey);
//		entity.setStudentName("Naman");
//		entity.setAddress(address);
//		entity.setMarks(477.0);
//
//		dao.saveStudent(entity);
		
		/* fetch student entity ======================= */

//		StudentEntity student = dao.fetchStudent(compsiteKey);
//		System.out.println("Student Name: " + student.getStudentName());
//		System.out.println("Student Marks: " + student.getMarks());
//		System.out.println("Student Section: " + compsiteKey.getSection());
//		System.out.println("Student Address: " + student.address);
		
		

		/* @IdClass Implementation  */
//		StudentDetailsKey key = new StudentDetailsKey();
//		key.setRollNumber(1001);
//		key.setSection("A");
		
		StudentDetailsEntity studentDetailsEntity = new StudentDetailsEntity();
		studentDetailsEntity.setCourse("Java Backend");
		studentDetailsEntity.setFees(10000.0);
		studentDetailsEntity.setRollNumber(1001);
		studentDetailsEntity.setSection("A");
		
		dao.saveStudentDetails(studentDetailsEntity);
	}
}
