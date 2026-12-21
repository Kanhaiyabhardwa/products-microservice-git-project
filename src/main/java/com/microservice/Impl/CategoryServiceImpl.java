package com.microservice.Impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.microservice.dtos.CategoryRequestDto;
import com.microservice.dtos.CategoryResponseDto;
import com.microservice.dtos.ExtendedCategoryResponseDto;
import com.microservice.entity.Category;
import com.microservice.entity.Product;
import com.microservice.mapping.CategoryMapping;
import com.microservice.mapping.ProductMapping;
import com.microservice.repository.CategoryRepository;
import com.microservice.services.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Override
	public CategoryResponseDto createCategory(CategoryRequestDto categoryRequestDto) {

		Category category = new Category();
		category.setName(categoryRequestDto.getName());
		category.setDescription(categoryRequestDto.getDescription());
		category.setCategoryId("cat :" + String.format("%05d", categoryRepository.getNextCategoryId()));
		Category savedCategory = categoryRepository.save(category);
		return CategoryMapping.toCategoryResponseDto(savedCategory);
	}

	@Override
	public ExtendedCategoryResponseDto getCategoryById(String categoryId) {
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new RuntimeException("category not found"));
		return convertToCategoryResponseDto(category);
	}

	@Override
	public List<ExtendedCategoryResponseDto> getAllCategory() {
		List<Category> categoryList = categoryRepository.findAll();
		List<ExtendedCategoryResponseDto> categoryResponseDtos = new ArrayList<>();
		for (Category category : categoryList) {
			ExtendedCategoryResponseDto categoryResponseDto = convertToCategoryResponseDto(category);
			categoryResponseDtos.add(categoryResponseDto);
		}
		return categoryResponseDtos;
	}

	@Override
	public CategoryResponseDto updateCategory(String categoryId, CategoryRequestDto categoryRequestDto) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteCategory(String categoryId) {
		// TODO Auto-generated method stub

	}

	private ExtendedCategoryResponseDto convertToCategoryResponseDto(Category category) {
		List<Product> productList = category.getProducts();
		return new ExtendedCategoryResponseDto(category.getCategoryId(), category.getName(), category.getDescription(),
				productList.stream().map(ProductMapping::toProductResponseDto).toList());
	}
}
