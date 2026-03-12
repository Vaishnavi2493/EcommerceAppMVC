package com.aadiandjava.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(name="products")
@Data
public class Product 
{
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	@NotBlank(message="Name Is required")
	@Size(min=4 ,max=10 ,message="Product Name Should Be At Least 5 Character Or Less Than 10 Character")
	private String name;
	
	@Positive(message="Price Should Be Positive")
	@NotNull(message="Price Is required")
	private Double price;
	
	
	@NotBlank(message="Category Is Required")
	private String category;
	
	@Positive(message="quantity Should Be Positive")
	@NotNull(message="Quantity Is Required")
	private Integer qty;

}
