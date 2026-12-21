package com.microservice.services;

import java.util.List;

import com.microservice.dtos.ProductRequestDto;
import com.microservice.dtos.ProductResponseDto;

public interface ProductService {
	
	ProductResponseDto createProduct(ProductRequestDto productRequestDto);
	
	ProductResponseDto getProductById(String ProductId);
	
	List<ProductResponseDto> getAllProduct();
	
	
	ProductResponseDto updateStock(String productId, Integer StockQuantity);
	

}
