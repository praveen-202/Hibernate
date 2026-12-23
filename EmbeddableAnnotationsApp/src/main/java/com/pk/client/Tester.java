package com.pk.client;

import com.pk.dao.StudentDAO;
import com.pk.dao.impl.StudentDAOImpl;
import com.pk.entity.StudentCompsiteKey;
import com.pk.entity.StudentEntity;

public class Tester {

	public static void main(String[] args) {
		
		StudentDAO dao = new StudentDAOImpl();
		
		/*
		 * save a student entity
		 */
//		StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
//		compsiteKey.setRollNumber(101);
//		compsiteKey.setSection("A");
//		
//		StudentEntity entity = new StudentEntity();
//		entity.setCompsiteKey(compsiteKey);
//		entity.setStudentName("Mohan");
//		entity.setMarks(498.0);
		
		//next student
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
		 
		 */
		
		/*
		 * fetch student entity
		 * */
		StudentCompsiteKey compsiteKey = new StudentCompsiteKey();
		compsiteKey.setRollNumber(101);
		compsiteKey.setSection("A");
		
		StudentEntity student = dao.fetchStudent(compsiteKey);
		System.out.println(student.getStudentName());
		System.out.println(student.getMarks());
		System.out.println(compsiteKey.getSection());		
	}
}
