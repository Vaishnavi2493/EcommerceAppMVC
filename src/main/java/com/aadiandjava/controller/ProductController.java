package com.aadiandjava.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.aadiandjava.entity.Product;
import com.aadiandjava.repo.ProductRepository;
import com.aadiandjava.service.ProductService;

import jakarta.validation.Valid;

@Controller
public class ProductController 
{
	
	@Autowired
	ProductService productservice;
	
	@Autowired
	ProductRepository productrepository;
	
	@GetMapping({"/","/product-form"})
	public String product_form(Model model)
	{
		Product product=new Product();
//		product.setName("Laptop");
//		product.setPrice(75000.0);
//		product.setQty(1);
		model.addAttribute("product",product);
		return "product-form";
	}
	
	@GetMapping("/update")
	public String updateform(@RequestParam int id,Model model)
	{
		Product product=productservice.getById(id);
		model.addAttribute("product",product);
		return "update-form";
	}
	
//	@GetMapping("/products")
//	public String getProducts(Model model)
//	{
//		List<Product> allproducts=productservice.getAllProducts();
//		model.addAttribute("products",allproducts);
//		return "products";
//	}
	
	@GetMapping("/products")
	public String getProducts(@RequestParam(defaultValue ="1")int page, Model model)
	{
		PageRequest of=PageRequest.of(page,5);
		Page<Product> productpage=productrepository.findAll(of);
		
		model.addAttribute("products",productpage.getContent());
		model.addAttribute("currentpage",page);
		model.addAttribute("totalpages",productpage.getTotalPages());
		return "products";
	}
	
	@PostMapping("/save")
	public String save(@Valid Product product, BindingResult result, Model model,RedirectAttributes attribute)
	{
		
		if(result.hasErrors())
		{
			System.err.println(result);
			return "product-form";
		}

		productservice.saveProduct(product);
		attribute.addFlashAttribute("msg","Product Saved Sucessfully");
		return "redirect:/products";
	}
	
	@GetMapping("/delete")
	public String delete(@RequestParam int id,RedirectAttributes attribute)
	{
		productservice.delete(id);
		attribute.addFlashAttribute("msg","Product Delete Sucessfully");
		return "redirect:/products";
	}

	
}
