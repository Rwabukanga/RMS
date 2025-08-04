package com.rms.rms.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.rms.rms.domain.Reservation;

import jakarta.persistence.Table;

public interface ReservationService {
    
    // Basic CRUD operations
    Reservation saveReservation(Reservation reservation);
    Optional<Reservation> getReservationById(Long id);
    List<Reservation> getAllReservations();
    Reservation updateReservation(Reservation reservation);
    void deleteReservation(Long id);
    
    // Business specific methods
    List<Reservation> getReservationsByCustomer(Long customerId);
    List<Reservation> getReservationsByTable(Long tableId);
    //List<Reservation> getReservationsByDateRange(LocalDateTime startDate, LocalDateTime endDate);
    //List<Reservation> getTodaysReservations();
    //List<Reservation> getUpcomingReservations(Long customerId);
    //boolean isTableAvailable(Long tableId, LocalDateTime dateTime, Integer duration);
    List<Table> getAvailableTables(LocalDateTime dateTime, Integer duration, Integer capacity);
    Reservation createReservation(Long customerId, Long tableId, LocalDateTime dateTime, Integer partySize);
    void cancelReservation(Long reservationId);
    List<Reservation> getReservationsByStatus(String status);
}
