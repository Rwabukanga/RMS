package com.rms.rms.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.OrderItem;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    // Find order items by order ID
    List<OrderItem> findByOrderOrderId(Long orderId);
    
    // Find order items by menu item ID
    List<OrderItem> findByMenuItemMenuItemId(Long menuItemId);
    
    // Find most popular menu items
//    @Query("SELECT oi.menuItem.menuItemId, oi.menuItem.itemName, SUM(oi.quantity) as totalOrdered " +
//           "FROM OrderItem oi GROUP BY oi.menuItem.menuItemId, oi.menuItem.itemName " +
//           "ORDER BY totalOrdered DESC")
//    List<Object[]> findMostPopularMenuItems();
    
    // Find order items within date range
//    @Query("SELECT oi FROM OrderItem oi WHERE oi.order.orderDateTime BETWEEN :startDate AND :endDate")
//    List<OrderItem> findOrderItemsByDateRange(@Param("startDate") LocalDateTime startDate, 
//                                            @Param("endDate") LocalDateTime endDate);
    
    // Calculate total quantity for a menu item
    @Query("SELECT SUM(oi.quantity) FROM OrderItem oi WHERE oi.menuItem.menuItemId = :menuItemId")
    Long getTotalQuantityByMenuItem(@Param("menuItemId") Long menuItemId);
    
    // Find order items by special instructions
    List<OrderItem> findBySpecialInstructionsContainingIgnoreCase(String instruction);
}
