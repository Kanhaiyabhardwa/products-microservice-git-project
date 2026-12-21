package com.microservice.dtos;

import java.security.PrivateKey;
import java.time.LocalDateTime;

import com.microservice.entity.Category;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductResponseDto {

	private String productId;
	private String name;
	private String description;
	private Double price;
	private Integer stockQuantity;
	private Boolean inStock;
	private String categoryName;
	
}
