package com.pk.client;

import com.pk.dao.ProductDAO;
import com.pk.dao.impl.ProductDAOImpl;
import com.pk.entity.ProductEntity;

public class Client {

	public static void main(String[] args) {
		
		ProductDAO productDAO = new ProductDAOImpl();
		
        // 1. INSERT PRODUCT
		ProductEntity product = new ProductEntity();
		
//		product.setProductId(102);
//		product.setProductName("Moniter");
//		product.setQuantity(10);
//		product.setUnitprice(15000.0);
//		
//		productDAO.saveProduct(product);
//		
//		// 2. RETRIEVE PRODUCT BY ID
//		ProductEntity retrivedProduct = productDAO.loadProductById(101);
//		
//		System.out.println("\nProduct Details:");
//		
//		if(retrivedProduct != null) {
//			System.out.println(retrivedProduct);
//		}else {
//			System.out.println("Product Not Found!");
//		}
//		
//		// 3. UPDATE PRODUCT BY ID
//		
//		ProductEntity updatedProduct = productDAO.updateProductById(101, 75000d);
//		System.out.println("\nUpdated Product Details:");
//		
//		if(updatedProduct != null) {
//			System.out.println(updatedProduct);
//		}else {
//			System.out.println("Product not found!");
//		}
		
		 // 4. DELETE PRODUCT BY ID
		productDAO.deleteProductById(101);
        System.out.println("\nProduct deletion operation completed.");

		
	}
}
