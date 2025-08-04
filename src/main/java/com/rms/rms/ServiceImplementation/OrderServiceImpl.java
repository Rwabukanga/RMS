package com.rms.rms.ServiceImplementation;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rms.rms.domain.Order;
import com.rms.rms.domain.Order.OrderStatus;
import com.rms.rms.domain.OrderItem;
import com.rms.rms.exception.OrderNotFoundException;
import com.rms.rms.repository.OrderItemRepository;
import com.rms.rms.repository.OrderRepository;
import com.rms.rms.repository.ReservationRepository;
import com.rms.rms.repository.StaffRepository;
import com.rms.rms.service.OrderService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    @Autowired
    private ReservationRepository reservationRepository;
    
    @Autowired
    private StaffRepository staffRepository;
    
    @Override
    public Order saveOrder(Order order) {
        if (order.getOrderDate() == null) {
            order.setOrderDate(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }
    
    @Override
    @Transactional
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }
    
    @Override
    @Transactional
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    
    @Override
    public Order updateOrder(Order order) {
        if (order.getOrderId() == null || !orderRepository.existsById(order.getOrderId())) {
            throw new OrderNotFoundException("Order not found with id: " + order.getOrderId());
        }
        return orderRepository.save(order);
    }
    
    @Override
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
    
//    @Override
//    @Transactional
//    public List<Order> getOrdersByReservation(Long reservationId) {
//        return orderRepository.findByReservationReservationId(reservationId);
//    }
    
    @Override
    @Transactional
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }
    
//    @Override
//    @Transactional
//    public List<Order> getOrdersByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
//        return orderRepository.findByOrderDateTimeBetween(startDate, endDate);
//    }
    
//    @Override
//    @Transactional
//    public List<Order> getTodaysOrders() {
//        return orderRepository.findTodaysOrders();
//    }
    
//    @Override
//    @Transactional
//    public BigDecimal calculateTotalSales(LocalDateTime startDate, LocalDateTime endDate) {
//        BigDecimal total = orderRepository.calculateTotalSales(startDate, endDate);
//        return total != null ? total : BigDecimal.ZERO;
//    }
    
    @Override
    public Order createOrder(Long reservationId, Long staffId) {
        Order order = new Order();
        //order.setReservation(reservationRepository.findById(reservationId).orElseThrow());
        order.setStaff(staffRepository.findById(staffId).orElseThrow());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        order.setTotalAmount(BigDecimal.ZERO);
        
        return orderRepository.save(order);
    }
    
    @Override
    public void updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException("Order not found"));
        order.setStatus(OrderStatus.PENDING);
        orderRepository.save(order);
    }
    
//    @Override
//    @Transactional(readOnly = true)
//    public BigDecimal calculateOrderTotal(Long orderId) {
//        List<OrderItem> orderItems = orderItemRepository.findByOrderOrderId(orderId);
//        return orderItems.stream()
//                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
//                .reduce(BigDecimal.ZERO, BigDecimal::add);
//    }
    
//    @Override
//    @Transactional
//    public List<Order> getOrdersByCustomer(Long customerId) {
//        return orderRepository.findOrdersByCustomer(customerId);
//    }
    
//    @Override
//    @Transactional
//    public List<Order> getPendingOrders() {
//        return orderRepository.findByStatusOrderByOrderDateTimeAsc("PENDING");
//    }

	@Override
	public BigDecimal calculateOrderTotal(Long orderId) {
		// TODO Auto-generated method stub
		return null;
	}
}
