package com.rms.rms.ServiceImplementation;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.rms.rms.domain.MenuItem;
import com.rms.rms.exception.ResourceNotFoundException;
import com.rms.rms.repository.MenuItemRepository;
import com.rms.rms.service.MenuItemService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class MenuItemServiceImpl implements MenuItemService {
    
	 private final MenuItemRepository menuItemRepository;
	    
	    @Autowired
	    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
	        this.menuItemRepository = menuItemRepository;
	    }
	    
	    @Override
	    public MenuItem createMenuItem(MenuItem menuItem) {
	        // Validate unique name
//	        if (menuItemRepository.existsByNameIgnoreCase(menuItem.getName())) {
//	            throw new DuplicateResourceException("Menu item with name '" + menuItem.getName() + "' already exists");
//	        }
	        
	        // Set default availability if not specified
	        if (menuItem.getIsAvailable() == null) {
	            menuItem.setIsAvailable(true);
	        }
	        
	        return menuItemRepository.save(menuItem);
	    }
	    
	    @Override
	    @Transactional
	    public Optional<MenuItem> getMenuItemById(Long id) {
	        return menuItemRepository.findById(id);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAllMenuItems() {
	        return menuItemRepository.findAll();
	    }
	    
	    @Override
	    public MenuItem updateMenuItem(Long id, MenuItem menuItem) {
	        MenuItem existingMenuItem = menuItemRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
	        
	        // Validate unique name for update
//	        if (!isMenuItemNameUniqueForUpdate(id, menuItem.getName())) {
//	            throw new DuplicateResourceException("Menu item with name '" + menuItem.getName() + "' already exists");
//	        }
	        
	        // Update fields
	        existingMenuItem.setName(menuItem.getName());
	        existingMenuItem.setDescription(menuItem.getDescription());
	        existingMenuItem.setPrice(menuItem.getPrice());
	        existingMenuItem.setImageUrl(menuItem.getImageUrl());
	        existingMenuItem.setIsAvailable(menuItem.getIsAvailable());
	        existingMenuItem.setIngredients(menuItem.getIngredients());
	        existingMenuItem.setAllergens(menuItem.getAllergens());
	        existingMenuItem.setCategory(menuItem.getCategory());
	        
	        return menuItemRepository.save(existingMenuItem);
	    }
	    
	    @Override
	    public void deleteMenuItem(Long id) {
	        if (!menuItemRepository.existsById(id)) {
	            throw new ResourceNotFoundException("Menu item not found with id: " + id);
	        }
	        menuItemRepository.deleteById(id);
	    }
	    
	    @Override
	    @Transactional
	    public boolean existsById(Long id) {
	        return menuItemRepository.existsById(id);
	    }
	    
	    @Override
	    @Transactional
	    public Optional<MenuItem> findByName(String name) {
	        return menuItemRepository.findByName(name);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> searchByName(String name) {
	        return menuItemRepository.findByNameContainingIgnoreCase(name);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsByCategory(Long categoryId) {
	        return menuItemRepository.findByCategoryCategoryId(categoryId);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItems() {
	        return menuItemRepository.findByIsAvailableTrue();
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getUnavailableMenuItems() {
	        return menuItemRepository.findByIsAvailableFalse();
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
	        return menuItemRepository.findByPriceBetween(minPrice, maxPrice);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsUnderPrice(BigDecimal maxPrice) {
	        return menuItemRepository.findByPriceLessThanEqual(maxPrice);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsOverPrice(BigDecimal minPrice) {
	        return menuItemRepository.findByPriceGreaterThanEqual(minPrice);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItemsByCategory(Long categoryId) {
	        return menuItemRepository.findByCategoryCategoryIdAndIsAvailableTrue(categoryId);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsByCategories(List<Long> categoryIds) {
	        return menuItemRepository.findByCategoryCategoryIdIn(categoryIds);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItemsByCategories(List<Long> categoryIds) {
	        return menuItemRepository.findByCategoryCategoryIdInAndIsAvailableTrue(categoryIds);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsByIngredient(String ingredient) {
	        return menuItemRepository.findByIngredientsContainingIgnoreCase(ingredient);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsWithAllergen(String allergen) {
	        return menuItemRepository.findByAllergensContainingIgnoreCase(allergen);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsWithoutAllergen(String allergen) {
	        return menuItemRepository.findByAllergenNotContaining(allergen);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItemsSortedByPrice(boolean ascending) {
	        return ascending ? 
	            menuItemRepository.findByIsAvailableTrueOrderByPriceAsc() :
	            menuItemRepository.findByIsAvailableTrueOrderByPriceDesc();
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItemsSortedByName() {
	        return menuItemRepository.findByIsAvailableTrueOrderByNameAsc();
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getMenuItemsByCategorySortedByPrice(Long categoryId) {
	        return menuItemRepository.findByCategoryCategoryIdAndIsAvailableTrueOrderByPriceAsc(categoryId);
	    }
	    
	    @Override
	    @Transactional
	    public Page<MenuItem> getMenuItemsPaginated(Pageable pageable) {
	        return menuItemRepository.findAll(pageable);
	    }
	    
	    @Override
	    @Transactional
	    public Page<MenuItem> getAvailableMenuItemsPaginated(Pageable pageable) {
	        return menuItemRepository.findAll(pageable);
	    }
	    
	    @Override
	    public MenuItem toggleAvailability(Long id) {
	        MenuItem menuItem = menuItemRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
	        
	        menuItem.setIsAvailable(!menuItem.getIsAvailable());
	        return menuItemRepository.save(menuItem);
	    }
	    
	    @Override
	    public MenuItem updatePrice(Long id, BigDecimal newPrice) {
	        MenuItem menuItem = menuItemRepository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found with id: " + id));
	        
	        if (newPrice.compareTo(BigDecimal.ZERO) < 0) {
	            throw new IllegalArgumentException("Price cannot be negative");
	        }
	        
	        menuItem.setPrice(newPrice);
	        return menuItemRepository.save(menuItem);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getPopularMenuItems() {
	        return menuItemRepository.findPopularItems();
	    }
	    
	    @Override
	    @Transactional
	    public Long countAvailableMenuItemsByCategory(Long categoryId) {
	        return menuItemRepository.countAvailableItemsByCategory(categoryId);
	    }
	    
	    @Override
	    @Transactional
	    public List<MenuItem> getAvailableMenuItemsByCategoryAndPriceRange(
	            Long categoryId, BigDecimal minPrice, BigDecimal maxPrice) {
	        return menuItemRepository.findAvailableItemsByCategoryAndPriceRange(categoryId, minPrice, maxPrice);
	    }
	    
	    @Override
	    @Transactional
	    public boolean isMenuItemNameUnique(String name) {
	        return !menuItemRepository.existsByNameIgnoreCase(name);
	    }
	    
	    @Override
	    @Transactional
	    public boolean isMenuItemNameUniqueForUpdate(Long id, String name) {
	        Optional<MenuItem> existingMenuItem = menuItemRepository.findByName(name);
	        return existingMenuItem.isEmpty() || existingMenuItem.get().getMenuItemId().equals(id);
	    }
}

