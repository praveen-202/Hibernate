package com.pk.dao;

import com.pk.entity.StudentCompsiteKey;
import com.pk.entity.StudentDetailsEntity;
import com.pk.entity.StudentEntity;

public interface StudentDAO {

	void saveStudent(StudentEntity studentEntity);
	
	StudentEntity fetchStudent(StudentCompsiteKey compsiteKey);
	
	void saveStudentDetails(StudentDetailsEntity studentDetailsEntity);
}
