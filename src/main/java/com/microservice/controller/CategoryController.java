package com.microservice.controller;

import java.security.PrivateKey;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.dtos.CategoryRequestDto;
import com.microservice.dtos.CategoryResponseDto;
import com.microservice.dtos.ExtendedCategoryResponseDto;
import com.microservice.services.CategoryService;

@RestController
@RequestMapping("/categories")
public class CategoryController {

	private CategoryService categoryService;
	
	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}
	
	
	@PostMapping("/create")
	public CategoryResponseDto createCategory(@RequestBody CategoryRequestDto categoryRequestDto) {
		return categoryService.createCategory(categoryRequestDto);
	}
	
	
	@GetMapping("/list")
	public List<ExtendedCategoryResponseDto> getAllCategory(){
		return categoryService.getAllCategory();
	}
	
	@GetMapping("/{categoryId}")
	public ExtendedCategoryResponseDto gatCategoryById(@PathVariable String categoryId) {
		return categoryService.getCategoryById(categoryId);
	}
	
}