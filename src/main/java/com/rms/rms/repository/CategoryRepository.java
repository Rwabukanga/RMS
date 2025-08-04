package com.rms.rms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    // Find category by name
    Optional<Category> findByName(String Name);
    
    // Find categories by name containing
    List<Category> findByNameContainingIgnoreCase(String Name);
    
    // Find categories with menu items
    @Query("SELECT DISTINCT c FROM Category c WHERE c.menuItems IS NOT EMPTY")
    List<Category> findCategoriesWithMenuItems();
    
    // Check if category name exists
    boolean existsByName(String categoryName);
    
    // Find categories ordered by name
    List<Category> findAllByOrderByNameAsc();
}
