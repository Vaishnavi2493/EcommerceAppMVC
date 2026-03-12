package com.aadiandjava.service;

import java.util.List;
import java.util.Optional;

import com.aadiandjava.entity.Product;

public interface ProductService 
{
	
	public abstract void saveProduct(Product product);
	
	public abstract List<Product> getAllProducts();
	
	public abstract Product getById(int id);
	
	public void delete(int id);
	
	

}
