package com.microservice.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.ValueGenerationType;

import com.microservice.config.IdGenerator;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Category {

	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private String categoryId;
	private String name;
	private String description;
//	@OneToMany
//	private List<Product> products;
	 @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
	    private List<Product> products = new ArrayList<>();
	
//	@PrePersist   
//	public void generateId() {
//		if(this.categoryId == null) {
//			this.categoryId = "cat :"+String.format("%05d", IdGenerator.getNextCategoryId());
//		}
//	}
	
}
