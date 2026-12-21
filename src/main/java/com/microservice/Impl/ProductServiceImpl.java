package com.microservice.Impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.microservice.dtos.ProductRequestDto;
import com.microservice.dtos.ProductResponseDto;
import com.microservice.entity.Category;
import com.microservice.entity.Product;
import com.microservice.repository.CategoryRepository;
import com.microservice.repository.ProductRepository;
import com.microservice.services.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;

	@Override
	public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {
		Category category = categoryRepository.findById(productRequestDto.getCategoryId())
				.orElseThrow(() -> new RuntimeException("Category not found"));
		Product product = new Product();
		product.setName(productRequestDto.getName());
		product.setPrice(productRequestDto.getPrice());
		product.setStockQuantity(productRequestDto.getStockQuantity());
		product.setDescription(productRequestDto.getDescription());
		product.setCategory(category);
		product.setProductId("prod :" + String.format("%05d", productRepository.getNextProductId()));
		Product saveProduct = productRepository.save(product);
		ProductResponseDto productResponseDto = convertToDto(saveProduct);
		return productResponseDto;
	}

	
	@Override
	public ProductResponseDto getProductById(String ProductId) {
		Product product = productRepository.findById(ProductId)
				.orElseThrow(() -> new RuntimeException("Product not found"));
		return convertToDto(product);
	}

	  
	@Override
	public List<ProductResponseDto> getAllProduct() {
		return productRepository.findAll().stream().map(this::convertToDto).toList();
	}
	
	
	@Override
	public ProductResponseDto updateStock(String productId, Integer StockQuantity) {
		Product product = productRepository.findById(productId)
				.orElseThrow(() -> new RuntimeException("product not found"));
		product.setStockQuantity(StockQuantity);
		productRepository.save(product);
		return convertToDto(product);
	}

	
	private ProductResponseDto convertToDto(Product product) {
		ProductResponseDto productResponseDto = new ProductResponseDto();
		productResponseDto.setProductId(product.getProductId());
		productResponseDto.setName(product.getName());
		productResponseDto.setPrice(product.getPrice());
		productResponseDto.setDescription(product.getDescription());
		productResponseDto.setInStock(product.getInStock());
		productResponseDto.setStockQuantity(product.getStockQuantity());
		return productResponseDto;
	}

}
