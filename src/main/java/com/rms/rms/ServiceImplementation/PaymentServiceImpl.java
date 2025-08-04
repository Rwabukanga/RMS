//package com.rms.rms.ServiceImplementation;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.rms.rms.domain.Payment;
//import com.rms.rms.exception.DuplicatePaymentException;
//import com.rms.rms.exception.PaymentNotFoundException;
//import com.rms.rms.repository.OrderRepository;
//import com.rms.rms.repository.PaymentRepository;
//import com.rms.rms.repository.StaffRepository;
//import com.rms.rms.service.PaymentService;
//
//import jakarta.transaction.Transactional;
//
//@Service
//@Transactional
//public class PaymentServiceImpl implements PaymentService {
//    
//    @Autowired
//    private PaymentRepository paymentRepository;
//    
//    @Autowired
//    private OrderRepository orderRepository;
//    
//    @Autowired
//    private StaffRepository staffRepository;
//    
//    @Override
//    public Payment savePayment(Payment payment) {
//        validatePayment(payment);
//        if (payment.getPaymentDate() == null) {
//            payment.setPaymentDate(LocalDateTime.now());
//        }
//        return paymentRepository.save(payment);
//    }
//    
//    @Override
//    @Transactional
//    public Optional<Payment> getPaymentById(Long id) {
//        return paymentRepository.findById(id);
//    }
//    
//    @Override
//    @Transactional
//    public List<Payment> getAllPayments() {
//        return paymentRepository.findAll();
//    }
//    
//    @Override
//    public Payment updatePayment(Payment payment) {
//        if (payment.getPaymentId() == null || !paymentRepository.existsById(payment.getPaymentId())) {
//            throw new PaymentNotFoundException("Payment not found with id: " + payment.getPaymentId());
//        }
//        validatePayment(payment);
//        return paymentRepository.save(payment);
//    }
//    
//    @Override
//    public void deletePayment(Long id) {
//        if (!paymentRepository.existsById(id)) {
//            throw new PaymentNotFoundException("Payment not found with id: " + id);
//        }
//        paymentRepository.deleteById(id);
//    }
//    
//    @Override
//    @Transactional
//    public Optional<Payment> getPaymentByOrderId(Long orderId) {
//        return paymentRepository.findByOrderOrderId(orderId);
//    }
//    
//    @Override
//    @Transactional
//    public List<Payment> getPaymentsByMethod(String paymentMethod) {
//        return paymentRepository.findByPaymentMethod(paymentMethod);
//    }
//    
//    @Override
//    @Transactional
//    public List<Payment> getPaymentsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
//        return paymentRepository.findByPaymentDateTimeBetween(startDate, endDate);
//    }
//    
//    @Override
//    @Transactional
//    public List<Payment> getTodaysPayments() {
//        return paymentRepository.findTodaysPayments();
//    }
//    
//    @Override
//    @Transactional
//    public BigDecimal calculateTotalPayments(LocalDateTime startDate, LocalDateTime endDate) {
//        BigDecimal total = paymentRepository.calculateTotalPayments(startDate, endDate);
//        return total != null ? total : BigDecimal.ZERO;
//    }
//    
//    @Override
//    public Payment processPayment(Long orderId, String paymentMethod, BigDecimal amount, Long staffId) {
//        // Check if payment already exists for this order (one-to-one relationship)
//        Optional<Payment> existingPayment = paymentRepository.findByOrderOrderId(orderId);
//        if (existingPayment.isPresent()) {
//            throw new DuplicatePaymentException("Payment already exists for order: " + orderId);
//        }
//        
//        // Validate that the order exists
//        if (!orderRepository.existsById(orderId)) {
//            throw new IllegalArgumentException("Order not found with id: " + orderId);
//        }
//        
//        // Validate that the staff exists
//        if (!staffRepository.existsById(staffId)) {
//            throw new IllegalArgumentException("Staff not found with id: " + staffId);
//        }
//        
//        Payment payment = new Payment();
//        payment.setOrder(orderRepository.findById(orderId).orElseThrow());
//        //payment.setPaymentMethod(paymentMethod);
//        payment.setAmount(amount);
//        //payment.setStaff(staffRepository.findById(staffId).orElseThrow());
//        payment.setPaymentDate(LocalDateTime.now());
//        
//        return paymentRepository.save(payment);
//    }
//    
//    @Override
//    @Transactional
//    public Map<String, BigDecimal> getPaymentSummaryByMethod(LocalDateTime startDate, LocalDateTime endDate) {
//        List<Object[]> results = paymentRepository.getPaymentSummaryByMethod(startDate, endDate);
//        Map<String, BigDecimal> summary = new HashMap<>();
//        
//        for (Object[] result : results) {
//            String method = (String) result[0];
//            BigDecimal amount = (BigDecimal) result[1];
//            summary.put(method, amount != null ? amount : BigDecimal.ZERO);
//        }
//        
//        return summary;
//    }
//    
//    @Override
//    @Transactional
//    public List<Payment> getPaymentsByStaff(Long staffId) {
//        return paymentRepository.findByStaffStaffId(staffId);
//    }
//    
//    /**
//     * Additional business methods for payment processing
//     */
//    
//    @Transactional
//    public List<Payment> getPaymentsByMethodAndDateRange(String paymentMethod, LocalDateTime startDate, LocalDateTime endDate) {
//        return paymentRepository.findByPaymentMethodAndPaymentDateTimeBetween(paymentMethod, startDate, endDate);
//    }
//    
//    @Transactional
//    public BigDecimal calculateDailyRevenue(LocalDateTime date) {
//        LocalDateTime startOfDay = date.toLocalDate().atStartOfDay();
//        LocalDateTime endOfDay = startOfDay.plusDays(1).minusNanos(1);
//        return calculateTotalPayments(startOfDay, endOfDay);
//    }
//    
//    @Transactional
//    public Map<String, Object> getPaymentStatistics(LocalDateTime startDate, LocalDateTime endDate) {
//        Map<String, Object> statistics = new HashMap<>();
//        
//        BigDecimal totalRevenue = calculateTotalPayments(startDate, endDate);
//        List<Payment> payments = getPaymentsByDateRange(startDate, endDate);
//        Map<String, BigDecimal> methodSummary = getPaymentSummaryByMethod(startDate, endDate);
//        
//        statistics.put("totalRevenue", totalRevenue);
//        statistics.put("totalTransactions", payments.size());
//        statistics.put("averageTransactionAmount", 
//            payments.isEmpty() ? BigDecimal.ZERO : totalRevenue.divide(BigDecimal.valueOf(payments.size()), 2, BigDecimal.ROUND_HALF_UP));
//        statistics.put("paymentMethodBreakdown", methodSummary);
//        
//        return statistics;
//    }
//    
//    public Payment refundPayment(Long paymentId, String reason, Long staffId) {
//        Payment originalPayment = paymentRepository.findById(paymentId)
//                .orElseThrow(() -> new PaymentNotFoundException("Payment not found"));
//        
//        // Create refund payment with negative amount
//        Payment refund = new Payment();
//        refund.setOrder(originalPayment.getOrder());
//        refund.setPaymentMethod(null);
//        refund.setAmount(originalPayment.getAmount().negate());
//        //refund.setStaff(staffRepository.findById(staffId).orElseThrow());
//        refund.setPaymentDate(LocalDateTime.now());
//        //refund.setNotes("Refund for payment ID: " + paymentId + ". Reason: " + reason);
//        
//        return paymentRepository.save(refund);
//    }
//    
//    @Transactional
//    public boolean isOrderPaid(Long orderId) {
//        return paymentRepository.findByOrderOrderId(orderId).isPresent();
//    }
//    
//    @Transactional
//    public List<Payment> getUnpaidOrders() {
//        // This would need a more complex query to find orders without payments
//        // For now, returning empty list as placeholder
//        return List.of();
//    }
//    
//    /**
//     * Private validation methods
//     */
//    
//    private void validatePayment(Payment payment) {
//        if (payment == null) {
//            throw new IllegalArgumentException("Payment cannot be null");
//        }
//        
//        if (payment.getAmount() == null || payment.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
//            throw new IllegalArgumentException("Payment amount must be greater than zero");
//        }
//        
////        if (payment.getPaymentMethod() == null || payment.getPaymentMethod().trim().isEmpty()) {
////            throw new IllegalArgumentException("Payment method is required");
////        }
//        
//        if (payment.getOrder() == null) {
//            throw new IllegalArgumentException("Order is required for payment");
//        }
//        
////        if (payment.getStaff() == null) {
////            throw new IllegalArgumentException("Staff member is required for payment processing");
////        }
//        
//        // Validate payment method values
//        List<String> validPaymentMethods = List.of("CASH", "CARD", "MOBILE", "CREDIT", "DEBIT", "REFUND");
//        if (!validPaymentMethods.contains(payment.getPaymentMethod().toUpperCase())) {
//            throw new IllegalArgumentException("Invalid payment method: " + payment.getPaymentMethod());
//        }
//    }
//    
//    private void validatePaymentAmount(BigDecimal amount, BigDecimal orderTotal) {
//        if (amount.compareTo(orderTotal) < 0) {
//            throw new IllegalArgumentException("Payment amount cannot be less than order total");
//        }
//    }
//    
//    /**
//     * Utility method to format payment method names
//     */
//    private String formatPaymentMethod(String method) {
//        if (method == null) return null;
//        return method.trim().toUpperCase();
//    }
//    
//    /**
//     * Method to handle partial payments (if business requires)
//     */
//    public Payment processPartialPayment(Long orderId, String paymentMethod, BigDecimal amount, Long staffId, String notes) {
//        Payment payment = new Payment();
//        payment.setOrder(orderRepository.findById(orderId).orElseThrow());
//        //payment.setPaymentMethod(formatPaymentMethod(paymentMethod));
//        payment.setAmount(amount);
//        //payment.setStaff(staffRepository.findById(staffId).orElseThrow());
//        payment.setPaymentDate(LocalDateTime.now());
//        //payment.setNotes(notes);
//        
//        validatePayment(payment);
//        return paymentRepository.save(payment);
//    }
//}
