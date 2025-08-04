package com.rms.rms.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
//    // Find payment by order ID (one-to-one relationship)
//    Optional<Payment> findByOrderOrderId(Long orderId);
//    
//    // Find payments by payment method
//    List<Payment> findByPaymentMethod(String paymentMethod);
//    
//    // Find payments by amount range
//    List<Payment> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);
//    
//    // Find payments within date range
//    List<Payment> findByPaymentDateTimeBetween(LocalDateTime startDate, LocalDateTime endDate);
//    
//    // Find payments by staff ID
//    List<Payment> findByStaffStaffId(Long staffId);
//    
//    // Find today's payments
//    @Query("SELECT p FROM Payment p WHERE DATE(p.paymentDateTime) = CURRENT_DATE")
//    List<Payment> findTodaysPayments();
//    
//    // Calculate total payments for date range
//    @Query("SELECT SUM(p.amount) FROM Payment p WHERE " +
//           "p.paymentDateTime BETWEEN :startDate AND :endDate")
//    BigDecimal calculateTotalPayments(@Param("startDate") LocalDateTime startDate, 
//                                    @Param("endDate") LocalDateTime endDate);
//    
//    // Find payments by method and date range
//    List<Payment> findByPaymentMethodAndPaymentDateTimeBetween(
//        String paymentMethod, LocalDateTime startDate, LocalDateTime endDate);
//    
//    // Calculate payments by method
//    @Query("SELECT p.paymentMethod, SUM(p.amount) FROM Payment p " +
//           "WHERE p.paymentDateTime BETWEEN :startDate AND :endDate " +
//           "GROUP BY p.paymentMethod")
//    List<Object[]> getPaymentSummaryByMethod(@Param("startDate") LocalDateTime startDate, 
//                                           @Param("endDate") LocalDateTime endDate);
}
