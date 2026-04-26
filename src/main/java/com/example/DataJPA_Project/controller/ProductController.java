package com.example.DataJPA_Project.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.DataJPA_Project.entity.Product;
import com.example.DataJPA_Project.projection.ProductView;
import com.example.DataJPA_Project.service.ProductService;

@RestController
public class ProductController {
	
	private final ProductService service;
	public ProductController(ProductService service) {
		this.service = service;
	}
	
	@GetMapping("/products")
	public List<Product> getAllProducts() {
		return service.getAllProducts();
		
	}
	
	@GetMapping("/products/name/{name}")
	public List<ProductView> getProductsByName(@PathVariable String name) {
		return service.getProductsByName(name);
	}
	
	@GetMapping("/products/page/{page}/size/{size}")
	public List<Product> getProducts(@PathVariable int page, @PathVariable int size) {
		return service.getProducts(page, size);
	}
	
	@PostMapping("/products")
	public String addProduct(@RequestBody Product product) {
		return service.addProduct(product);
	}
	
	@DeleteMapping("/products/{id}")
	public String deleteProduct(@PathVariable int id) {
		return service.deleteProduct(id);
	}
	
	@PutMapping("/products/{id}")
	public String updateProduct(@PathVariable int id, @RequestBody Product updatedProduct) {
		return service.updateProduct(id, updatedProduct);
	}
}
