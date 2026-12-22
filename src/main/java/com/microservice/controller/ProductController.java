package com.microservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.dtos.ProductRequestDto;
import com.microservice.dtos.ProductResponseDto;
import com.microservice.services.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	private ProductService productService;
	
	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	
	@PostMapping("/create")
	public ProductResponseDto createProduct(@RequestBody ProductRequestDto productRequestDto) {
		return productService.createProduct(productRequestDto);
	}
	
	
	@GetMapping("/{productId}")
	public ProductResponseDto getProductById(@PathVariable String productId) {
		return productService.getProductById(productId);
	}
	
	
	@GetMapping("/list")
	public List<ProductResponseDto> getAllProduct(){
		return productService.getAllProduct();
	}
	
	
	@PutMapping("/{productId}")  // patch use for only one column updated  and puthMapping use to more than one column changes
	public ProductResponseDto updateStock(@PathVariable String productId, @RequestParam Integer stockQuantity) {
		return productService.updateStock(productId, stockQuantity);
	}
	
	//test for commit change ddddddddddddddddddddddddddddddd
	
}
