package com.microservice.entity;

import java.time.LocalDateTime;
import org.hibernate.annotations.ManyToAny;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.microservice.config.IdGenerator;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product {

	@Id
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String productId;
	private String name;
	private String description;
	private Double price;
	private Integer stockQuantity;
	private Boolean inStock;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	@ManyToOne
	@JsonBackReference
	@JoinColumn(name = "category_id")
	private Category category; 
	
	@PrePersist // when time create 
	@PreUpdate  // when time update     * this method use to separate crate time and update time
	public void updateStockUpdated() {
		
		this.inStock = this.stockQuantity != null && this.stockQuantity > 0;
		if(createdAt == null) createdAt = LocalDateTime.now();
		updatedAt = LocalDateTime.now();
		
//		if(this.productId == null) {
//			this.productId ="prod :" + String.format("%05d", IdGenerator.getNextProductId());
//		}
//		
	}
	
}
