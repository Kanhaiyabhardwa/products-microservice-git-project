package com.microservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.microservice.entity.Product;

public interface ProductRepository extends JpaRepository<Product, String> {

	@Query(value = "SELECT nextval('product_id_seq')", nativeQuery = true)
	Long getNextProductId();

}
