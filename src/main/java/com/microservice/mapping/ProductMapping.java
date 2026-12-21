package com.microservice.mapping;

import com.microservice.dtos.ProductResponseDto;
import com.microservice.entity.Product;

public class ProductMapping {
	
	public static ProductResponseDto toProductResponseDto(Product product) {
		ProductResponseDto productResponseDto = new ProductResponseDto();
		productResponseDto.setProductId(product.getProductId());
		productResponseDto.setName(product.getName());
		productResponseDto.setPrice(product.getPrice());
		productResponseDto.setInStock(product.getInStock());
		productResponseDto.setDescription(product.getDescription());
		productResponseDto.setStockQuantity(product.getStockQuantity());
		 // Get category name
	    if (product.getCategory() != null) {
	        productResponseDto.setCategoryName(
	            product.getCategory().getName()
	        );
	    }
		return productResponseDto;
	}
	
	public static Product toProductEntity(ProductResponseDto productResponseDto) {
		Product product = new Product();
		//ProductResponseDto productResponseDto = new ProductResponseDto();
		product.setProductId(productResponseDto.getProductId());
		product.setName(productResponseDto.getName());
		product.setPrice(productResponseDto.getPrice());
		product.setInStock(productResponseDto.getInStock());
		product.setDescription(productResponseDto.getDescription());
		product.setStockQuantity(productResponseDto.getStockQuantity());
	//	product.setCategory(productResponseDto.getCategoryName());
		return product;
	}

}
