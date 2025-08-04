package com.rms.rms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Inventory;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    
//    Find inventory by inventory ID
      Optional<Inventory> findByInventoryId(Long inventoryId);
    
//    // Find inventory by item name
      List<Inventory> findByItemNameContainingIgnoreCase(String itemName);
      
      List<Inventory> findAll();
//    
//    // Find low stock items
//    @Query("SELECT i FROM Inventory i WHERE i.currentStock <= i.minimumStock")
//    List<Inventory> findLowStockItems();
//    
//    // Find items by stock quantity range
//    List<Inventory> findByCurrentStockBetween(Integer minStock, Integer maxStock);
//    
//    // Find items below minimum stock
//    List<Inventory> findByCurrentStockLessThanMinimumStock();
//    
//    // Find inventory items by last updated date
//    List<Inventory> findByLastUpdatedBetween(LocalDateTime startDate, LocalDateTime endDate);
//    
//    // Find items needing reorder
//    @Query("SELECT i FROM Inventory i WHERE i.currentStock < i.reorderLevel")
//    List<Inventory> findItemsNeedingReorder();
//    
//    // Find inventory by unit
//    List<Inventory> findByUnit(String unit);
//    
//    // Calculate total inventory value
//    @Query("SELECT SUM(i.currentStock * i.unitCost) FROM Inventory i")
//    Double calculateTotalInventoryValue();
//    
//    // Find most recently updated inventory
//    List<Inventory> findTop10ByOrderByLastUpdatedDesc();
}
