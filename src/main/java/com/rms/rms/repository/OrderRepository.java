package com.rms.rms.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Find orders by reservation ID
    //List<Order> findByReservationReservationId(Long reservationId);
    
    // Find orders by staff ID
    List<Order> findByStaffStaffId(Long staffId);
    
    // Find orders by status
    List<Order> findByStatus(String status);
    
    // Find orders within date range
    //List<Order> findByOrderDateTimeBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find orders by total amount range
    List<Order> findByTotalAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);
    
    // Find today's orders
//    @Query("SELECT o FROM Order o WHERE DATE(o.orderDateTime) = CURRENT_DATE")
//    List<Order> findTodaysOrders();
    
    // Calculate total sales for a date range
//    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE " +
//           "o.orderDateTime BETWEEN :startDate AND :endDate")
//    BigDecimal calculateTotalSales(@Param("startDate") LocalDateTime startDate, 
//                                 @Param("endDate") LocalDateTime endDate);
    
    // Find pending orders
    //List<Order> findByStatusOrderByOrderDateTimeAsc(String status);
    
    // Find orders by customer (through reservation)
//    @Query("SELECT o FROM Order o WHERE o.reservation.customer.customerId = :customerId")
//    List<Order> findOrdersByCustomer(@Param("customerId") Long customerId);
}

