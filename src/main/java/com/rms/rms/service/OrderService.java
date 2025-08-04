package com.rms.rms.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.rms.rms.domain.Order;

public interface OrderService {
    
    // Basic CRUD operations
    Order saveOrder(Order order);
    Optional<Order> getOrderById(Long id);
    List<Order> getAllOrders();
    Order updateOrder(Order order);
    void deleteOrder(Long id);
    
    // Business specific methods
    //List<Order> getOrdersByReservation(Long reservationId);
    List<Order> getOrdersByStatus(String status);
    //List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    //List<Order> getTodaysOrders();
    //BigDecimal calculateTotalSales(LocalDateTime startDate, LocalDateTime endDate);
    Order createOrder(Long reservationId, Long staffId);
    void updateOrderStatus(Long orderId, String status);
    BigDecimal calculateOrderTotal(Long orderId);
//    List<Order> getOrdersByCustomer(Long customerId);
    //List<Order> getPendingOrders();
}
