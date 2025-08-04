package com.rms.rms.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.rms.rms.domain.MenuItem;

public interface MenuItemService {
    
//    // Basic CRUD operations
//    MenuItem saveMenuItem(MenuItem menuItem);
//    Optional<MenuItem> getMenuItemById(Long id);
//    List<MenuItem> getAllMenuItems();
//    MenuItem updateMenuItem(MenuItem menuItem);
//    void deleteMenuItem(Long id);
//    
//    // Business specific methods
//    //List<MenuItem> getMenuItemsByCategory(Long categoryId);
//    List<MenuItem> getAvailableMenuItems();
//    List<MenuItem> getMenuItemsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
//    List<MenuItem> searchMenuItemsByName(String name);
//    //List<MenuItem> getMenuItemsByCategoryName(String categoryName);
//    List<MenuItem> getVegetarianMenuItems();
//    void updateMenuItemAvailability(Long menuItemId, Boolean availability);
//    //List<MenuItem> getMenuItemsBySupplier(Long supplierId);
//    List<MenuItem> getAffordableMenuItems(BigDecimal maxPrice);
	
	// Basic CRUD operations
    MenuItem createMenuItem(MenuItem menuItem);
    Optional<MenuItem> getMenuItemById(Long id);
    List<MenuItem> getAllMenuItems();
    MenuItem updateMenuItem(Long id, MenuItem menuItem);
    void deleteMenuItem(Long id);
    boolean existsById(Long id);
    
    // Search operations
    Optional<MenuItem> findByName(String name);
    List<MenuItem> searchByName(String name);
    List<MenuItem> getMenuItemsByCategory(Long categoryId);
    List<MenuItem> getAvailableMenuItems();
    List<MenuItem> getUnavailableMenuItems();
    
    // Price-based queries
    List<MenuItem> getMenuItemsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);
    List<MenuItem> getMenuItemsUnderPrice(BigDecimal maxPrice);
    List<MenuItem> getMenuItemsOverPrice(BigDecimal minPrice);
    
    // Advanced filtering
    List<MenuItem> getAvailableMenuItemsByCategory(Long categoryId);
    List<MenuItem> getMenuItemsByCategories(List<Long> categoryIds);
    List<MenuItem> getAvailableMenuItemsByCategories(List<Long> categoryIds);
    
    // Ingredient and allergen queries
    List<MenuItem> getMenuItemsByIngredient(String ingredient);
    List<MenuItem> getMenuItemsWithAllergen(String allergen);
    List<MenuItem> getMenuItemsWithoutAllergen(String allergen);
    
    // Sorting and pagination
    List<MenuItem> getAvailableMenuItemsSortedByPrice(boolean ascending);
    List<MenuItem> getAvailableMenuItemsSortedByName();
    List<MenuItem> getMenuItemsByCategorySortedByPrice(Long categoryId);
    Page<MenuItem> getMenuItemsPaginated(Pageable pageable);
    Page<MenuItem> getAvailableMenuItemsPaginated(Pageable pageable);
    
    // Business logic operations
    MenuItem toggleAvailability(Long id);
    MenuItem updatePrice(Long id, BigDecimal newPrice);
    List<MenuItem> getPopularMenuItems();
    Long countAvailableMenuItemsByCategory(Long categoryId);
    
    // Complex filtering
    List<MenuItem> getAvailableMenuItemsByCategoryAndPriceRange(
            Long categoryId, BigDecimal minPrice, BigDecimal maxPrice);
    
    // Validation
    boolean isMenuItemNameUnique(String name);
    boolean isMenuItemNameUniqueForUpdate(Long id, String name);
	
}
