package com.rms.rms.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rms.rms.domain.Category;
import com.rms.rms.dto.CategoryDto;
import com.rms.rms.repository.CategoryRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {
    
    private final CategoryRepository categoryRepository;
    
    // Get all categories
    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAllByOrderByNameAsc()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    // Get category by id
    public Optional<CategoryDto> getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .map(this::convertToDto);
    }
    
    // Get category by name
    public Optional<CategoryDto> getByName(String categoryName) {
        return categoryRepository.findByName(categoryName)
                .map(this::convertToDto);
    }
    
    // Search categories by name
    public List<CategoryDto> searchCategoriesByName(String categoryName) {
        return categoryRepository.findByNameContainingIgnoreCase(categoryName)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    // Get categories with menu items
    public List<CategoryDto> getCategoriesWithMenuItems() {
        return categoryRepository.findCategoriesWithMenuItems()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    // Create new category
    public CategoryDto createCategory(CategoryDto categoryDto) {
        if (categoryRepository.existsByName(categoryDto.getName())) {
            throw new IllegalArgumentException("Category with name '" + categoryDto.getName() + "' already exists");
        }
        
        Category category = convertToEntity(categoryDto);
        Category savedCategory = categoryRepository.save(category);
        return convertToDto(savedCategory);
    }
    
    // Update category
    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {
        Category existingCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
        
        // Check if name is being changed and if new name already exists
        if (!existingCategory.getName().equals(categoryDto.getName()) &&
            categoryRepository.existsByName(categoryDto.getName())) {
            throw new IllegalArgumentException("Category with name '" + categoryDto.getName() + "' already exists");
        }
        
        existingCategory.setName(categoryDto.getName());
        existingCategory.setDescription(categoryDto.getDescription());
        
        Category updatedCategory = categoryRepository.save(existingCategory);
        return convertToDto(updatedCategory);
    }
    
    // Delete category
    public void deleteCategory(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new RuntimeException("Category not found with id: " + id);
        }
        categoryRepository.deleteById(id);
    }
    
    // Check if category exists by name
    public boolean existsByName(String categoryName) {
        return categoryRepository.existsByName(categoryName);
    }
    
    // Convert Entity to DTO
    private CategoryDto convertToDto(Category category) {
        CategoryDto dto = new CategoryDto();
        //dto.setId(category.getId());
        dto.setName(category.getName());
        dto.setDescription(category.getDescription());
        dto.setIsActive(true);
        dto.setSortOrder(category.getSortOrder());
        dto.setMenuItems(category.getMenuItems() != null ? category.getMenuItems().size() : 0);
        return dto;
    }
    
    // Convert DTO to Entity
    private Category convertToEntity(CategoryDto categoryDto) {
        Category category = new Category();
        category.setName(categoryDto.getName());
        category.setDescription(categoryDto.getDescription());
        category.setIsActive(true);
        category.setSortOrder(category.getSortOrder());
        return category;
    }
}
