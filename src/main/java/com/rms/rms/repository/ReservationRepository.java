package com.rms.rms.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Reservation;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    
    // Find reservations by customer ID
    List<Reservation> findByCustomerCustomerId(Long customerId);
    
    // Find reservations by table ID
    List<Reservation> findByTableTableId(Long tableId);
    
    // Find reservations by staff ID
//    List<Reservation> findByStaffStaffId(Long staffId);
    
    // Find reservations for a specific date range
    //List<Reservation> findByReservationDateTimeBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find reservations for today
//    @Query("SELECT r FROM Reservation r WHERE DATE(r.reservationDateTime) = CURRENT_DATE")
//    List<Reservation> findTodaysReservations();
    
    // Find upcoming reservations for a customer
//    @Query("SELECT r FROM Reservation r WHERE r.customer.customerId = :customerId " +
//           "AND r.reservationDateTime > CURRENT_TIMESTAMP ORDER BY r.reservationDateTime")
//    List<Reservation> findUpcomingReservationsByCustomer(@Param("customerId") Long customerId);
    
    // Find reservations by status
    List<Reservation> findByStatus(String status);
    
    // Count reservations for a specific table and date
//    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.table.tableId = :tableId " +
//           "AND DATE(r.reservationDateTime) = DATE(:date)")
//    Long countReservationsByTableAndDate(@Param("tableId") Long tableId, 
//                                       @Param("date") LocalDateTime date);
}
