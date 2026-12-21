package com.microservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductRequestDto {
	
	private String name;
	private String description;
	private Double price;
	private Integer stockQuantity;
	private String categoryId ;

}
