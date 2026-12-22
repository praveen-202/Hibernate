package com.pk.dao.impl;

import com.pk.dao.ProductDAO;
import com.pk.entity.ProductEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class ProductDAOImpl implements ProductDAO{
	
	private EntityManagerFactory factory = Persistence.createEntityManagerFactory("my-persistence-unit");

	@Override
	public ProductEntity saveProduct(ProductEntity productEntity) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx = entityManager.getTransaction();
		tx.begin();
		
		try {
			entityManager.persist(productEntity);
			tx.commit();
			System.out.println("Product is Inserted to the Database....");
		}catch (Exception e) {
			tx.rollback();
			System.out.println("Error in inserting a product..."+e);
		}finally {
			entityManager.close();
		}
		
		return productEntity;
	}

	@Override
	public ProductEntity loadProductById(Integer productId) {
		EntityManager entityManager = factory.createEntityManager();
		/*
		 * find() : early load
		 * getReference : lazy load
		 * */
		
		ProductEntity p = entityManager.find(ProductEntity.class, productId);
		entityManager.close();
		return p;
	}

	@Override
	public ProductEntity updateProductById(Integer productId, Double newunitPriceDouble) {
		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx =entityManager.getTransaction();
		ProductEntity product = null;
		
		tx.begin();
		try {
			// Step 1: Find the existing product
			product = entityManager.find(ProductEntity.class, productId);
			
	        // Step 2: Check whether product exists
			if(product != null) {
	            // Step 3: Update the unit price
				product.setUnitprice(newunitPriceDouble);
				tx.commit();
				System.out.println("Product Updated Successfully...");
			}else {
				tx.rollback();
				System.out.println("Product not found with ID: "+productId);
			}
			
		} catch (Exception e) {
			if(tx.isActive()) {
				tx.rollback();
			}
		}finally {
			entityManager.close();
		}
		return product;
	}

	@Override
	public void deleteProductById(Integer productId) {

		EntityManager entityManager = factory.createEntityManager();
		EntityTransaction tx = entityManager.getTransaction();
		
		tx.begin();
		
		try {
			
	        // Step 1: Find the product
			ProductEntity product = entityManager.find(ProductEntity.class, productId);
			
			
	        // Step 2: Check whether product exists
			if (product != null) {
	            // Step 3: Delete the product
				entityManager.remove(product);
				
	            // Step 4: Commit transaction
				tx.commit();
				System.out.println("Product deleted successfully...");
			}else {
				 tx.rollback();
		            System.out.println("Product not found with ID: " + productId);
			}
			
		} catch (Exception e) {
			if(tx.isActive()) {
				tx.rollback();
				System.out.println("Error deleteing product: "+ e);
			}
		}finally {
			entityManager.close();
		}
		
	}

}
