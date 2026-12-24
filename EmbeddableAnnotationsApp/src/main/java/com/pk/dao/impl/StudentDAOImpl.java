package com.pk.dao.impl;

import com.pk.dao.StudentDAO;
import com.pk.entity.StudentCompsiteKey;
import com.pk.entity.StudentDetailsEntity;
import com.pk.entity.StudentEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class StudentDAOImpl implements StudentDAO {

	private EntityManagerFactory factory = Persistence.createEntityManagerFactory("my-persistence-unit");
	
	@Override
	public void saveStudent(StudentEntity studentEntity) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		try {
			entityManager.persist(studentEntity);
			transaction.commit();
			System.out.println("StudentEntity is persisted into Database..");
		} catch (Exception e) {
			transaction.rollback();
			System.out.println("Issue in persisting StudentEntity :"+e);
		} finally {
			entityManager.close();
		}		
	}

	@Override
	public StudentEntity fetchStudent(StudentCompsiteKey compsiteKey) {
		EntityManager entityManager = factory.createEntityManager();
	
		StudentEntity entity = entityManager.find(StudentEntity.class, compsiteKey)	;
		entityManager.close();
		return entity;
	}

	
	//This impl. is not related here with StudentEntity, I keep it separate to only understand the only implementation of @IdClass 
	@Override
	public void saveStudentDetails(StudentDetailsEntity studentDetailsEntity) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		transaction.begin();
		
		try {
			entityManager.persist(studentDetailsEntity);
			transaction.commit();
			System.out.println("StudentDetailsEntity is persisted into Database..");
		} catch (Exception e) {
			transaction.rollback();
			System.out.println("Issue in persisting StudentEntity :"+e);
		}finally {
			entityManager.close();
		}
	}
	
	

}
