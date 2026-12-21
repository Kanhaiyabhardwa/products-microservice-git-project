package com.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.microservice.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, String> {

	@Query(value = "SELECT nextval('category_id_seq')", nativeQuery = true)
	Long getNextCategoryId();

}
