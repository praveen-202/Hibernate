package com.pk.dao;

import com.pk.entity.ProductEntity;

public interface ProductDAO {

	ProductEntity saveProduct(ProductEntity productEntity);
	
	ProductEntity loadProductById(Integer productId);
	
	ProductEntity updateProductById(Integer productId, Double newunitPriceDouble);
	
	void deleteProductById(Integer productId);
	
	}
