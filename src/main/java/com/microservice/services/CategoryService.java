package com.microservice.services;

import java.util.List;

import com.microservice.dtos.CategoryRequestDto;
import com.microservice.dtos.CategoryResponseDto;
import com.microservice.dtos.ExtendedCategoryResponseDto;

public interface CategoryService {
	
	CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto);
	ExtendedCategoryResponseDto getCategoryById(String categoryId);
	List<ExtendedCategoryResponseDto> getAllCategory();
	CategoryResponseDto updateCategory(String categoryId, CategoryRequestDto categoryRequestDto);
	void deleteCategory(String categoryId);

}
