package com.aadiandjava.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.Product;
import com.aadiandjava.repo.ProductRepository;
import com.aadiandjava.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService
{

	@Autowired
	ProductRepository productrepository;
	
	
	@Override
	public void saveProduct(Product product) 
	{
		productrepository.save(product);
		
	}


	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productrepository.findAll();
	}


	@Override
	public Product getById(int id) 
	{
		Product product=null;
		Optional<Product> op=productrepository.findById(id);
		
		if(op.isPresent())
		{
			product=op.get();
		}
		return product;
	}


	@Override
	public void delete(int id) {
		productrepository.deleteById(id);
		
	}


	

}
