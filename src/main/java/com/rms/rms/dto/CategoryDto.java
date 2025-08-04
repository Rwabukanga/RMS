package com.rms.rms.dto;

import java.util.List;

import com.rms.rms.domain.Category;
import com.rms.rms.domain.MenuItem;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto { 
	
	
@Column(name = "name", nullable = false, length = 100)
private String name;

@Column(name = "description", columnDefinition = "TEXT")
private String description;

@Column(name = "sort_order")
private Integer sortOrder;

@Column(name = "is_active", nullable = false)
private Boolean isActive = true;


private int menuItems;

}
