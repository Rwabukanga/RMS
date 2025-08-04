package com.rms.rms.repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Category;
import com.rms.rms.domain.MenuItem;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
    
	// Find by name
    Optional<MenuItem> findByName(String name);
    
 // Find by name containing (case insensitive)
    List<MenuItem> findByNameContainingIgnoreCase(String name);
    
    // Find by category
    List<MenuItem> findByCategory(Category category);
    
    // Find by category ID
    List<MenuItem> findByCategoryCategoryId(Long categoryId);
    
    // Find available menu items
    List<MenuItem> findByIsAvailableTrue();
    
    // Find unavailable menu items
    List<MenuItem> findByIsAvailableFalse();
    
    // Find by availability status
    List<MenuItem> findByIsAvailable(Boolean isAvailable);
    
    // Find by price range
    List<MenuItem> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    
    // Find by price less than or equal
    List<MenuItem> findByPriceLessThanEqual(BigDecimal maxPrice);
    
    // Find by price greater than or equal
    List<MenuItem> findByPriceGreaterThanEqual(BigDecimal minPrice);
    
    // Find available items by category
    List<MenuItem> findByCategoryAndIsAvailableTrue(Category category);
    
    // Find available items by category ID
    List<MenuItem> findByCategoryCategoryIdAndIsAvailableTrue(Long categoryId);
    
    // Find by ingredients containing (case insensitive)
    List<MenuItem> findByIngredientsContainingIgnoreCase(String ingredient);
    
    // Find items without specific allergen
    @Query("SELECT m FROM MenuItem m WHERE m.allergens IS NULL OR m.allergens NOT LIKE %:allergen%")
    List<MenuItem> findByAllergenNotContaining(@Param("allergen") String allergen);
    
    // Find items with specific allergen
    List<MenuItem> findByAllergensContainingIgnoreCase(String allergen);
    
    // Custom query to find available items by category with price range
    @Query("SELECT m FROM MenuItem m WHERE m.category.categoryId = :categoryId " +
           "AND m.isAvailable = true AND m.price BETWEEN :minPrice AND :maxPrice")
    List<MenuItem> findAvailableItemsByCategoryAndPriceRange(
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice);
    
    // Find popular items (items with most orders)
    @Query("SELECT m FROM MenuItem m LEFT JOIN m.orderItems oi " +
           "GROUP BY m ORDER BY COUNT(oi) DESC")
    List<MenuItem> findPopularItems();
    
    // Count available items by category
    @Query("SELECT COUNT(m) FROM MenuItem m WHERE m.category.categoryId = :categoryId AND m.isAvailable = true")
    Long countAvailableItemsByCategory(@Param("categoryId") Long categoryId);
    
    // Find items by multiple categories
    List<MenuItem> findByCategoryCategoryIdIn(List<Long> categoryIds);
    
    // Find available items by multiple categories  
    List<MenuItem> findByCategoryCategoryIdInAndIsAvailableTrue(List<Long> categoryIds);
    
    // Check if menu item exists by name (case insensitive)
    boolean existsByNameIgnoreCase(String name);
    
    // Find items ordered by price ascending
    List<MenuItem> findByIsAvailableTrueOrderByPriceAsc();
    
    // Find items ordered by price descending
    List<MenuItem> findByIsAvailableTrueOrderByPriceDesc();
    
    // Find items ordered by name
    List<MenuItem> findByIsAvailableTrueOrderByNameAsc();
    
    // Find items by category ordered by price
    List<MenuItem> findByCategoryCategoryIdAndIsAvailableTrueOrderByPriceAsc(Long categoryId);
}
