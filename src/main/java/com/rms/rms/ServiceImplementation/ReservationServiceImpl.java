package com.rms.rms.ServiceImplementation;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rms.rms.domain.Reservation;
import com.rms.rms.exception.ReservationNotFoundException;
import com.rms.rms.exception.TableNotAvailableException;
import com.rms.rms.repository.CustomerRepository;
import com.rms.rms.repository.ReservationRepository;
import com.rms.rms.service.ReservationService;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ReservationServiceImpl implements ReservationService {
    
    @Autowired
    private ReservationRepository reservationRepository;
    
//    @Autowired
//    private TableRepository tableRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Override
    public Reservation saveReservation(Reservation reservation) {
        validateReservation(reservation);
        return reservationRepository.save(reservation);
    }
    
    @Override
    @Transactional
    public Optional<Reservation> getReservationById(Long id) {
        return reservationRepository.findById(id);
    }
    
    @Override
    @Transactional
    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }
    
    @Override
    public Reservation updateReservation(Reservation reservation) {
        if (reservation.getReservationId() == null || !reservationRepository.existsById(reservation.getReservationId())) {
            throw new ReservationNotFoundException("Reservation not found with id: " + reservation.getReservationId());
        }
        return reservationRepository.save(reservation);
    }
    
    @Override
    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ReservationNotFoundException("Reservation not found with id: " + id);
        }
        reservationRepository.deleteById(id);
    }
    
    @Override
    @Transactional
    public List<Reservation> getReservationsByCustomer(Long customerId) {
        return reservationRepository.findByCustomerCustomerId(customerId);
    }
    
    @Override
    @Transactional
    public List<Reservation> getReservationsByTable(Long tableId) {
        return reservationRepository.findByTableTableId(tableId);
    }
    
//    @Override
//    @Transactional
//    public List<Reservation> getReservationsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
//        return reservationRepository.findByReservationDateTimeBetween(startDate, endDate);
//    }
    
//    @Override
//    @Transactional
//    public List<Reservation> getTodaysReservations() {
//        return reservationRepository.findTodaysReservations();
//    }
    
//    @Override
//    @Transactional
//    public List<Reservation> getUpcomingReservations(Long customerId) {
//        return reservationRepository.findUpcomingReservationsByCustomer(customerId);
//    }
    
//    @Override
//    @Transactional
//    public boolean isTableAvailable(Long tableId, LocalDateTime dateTime, Integer duration) {
//        LocalDateTime endTime = dateTime.plusHours(duration != null ? duration : 2); // Default 2 hours
//        Long conflictCount = reservationRepository.countReservationsByTableAndDate(tableId, dateTime);
//        return conflictCount == 0;
//    }
    
//    @Override
//    @Transactional
//    public List<Table> getAvailableTables(LocalDateTime dateTime, Integer duration, Integer capacity) {
//        LocalDateTime startTime = dateTime;
//        LocalDateTime endTime = dateTime.plusHours(duration != null ? duration : 2);
//        List<Table> availableTables = tableRepository.findAvailableTablesForPeriod(startTime, endTime);
//        
//        if (capacity != null) {
//            return availableTables.stream()
//                    .filter(table -> table.getCapacity() >= capacity)
//                    .toList();
//        }
//        return availableTables;
//    }
    
    @Override
    public Reservation createReservation(Long customerId, Long tableId, LocalDateTime dateTime, Integer partySize) {
//        if (!isTableAvailable(tableId, dateTime, 2)) {
//            throw new TableNotAvailableException("Table is not available at the requested time");
//        }
        
        Reservation reservation = new Reservation();
        reservation.setCustomer(customerRepository.findById(customerId).orElseThrow());
        //reservation.setTable(tableRepository.findById(tableId).orElseThrow());
        reservation.setReservationDate(dateTime);
        reservation.setPartySize(partySize);
        reservation.getStatus();
        
        return reservationRepository.save(reservation);
    }
    
    @Override
    public void cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ReservationNotFoundException("Reservation not found"));
        reservation.getStatus();
        reservationRepository.save(reservation);
    }
    
    @Override
    @Transactional
    public List<Reservation> getReservationsByStatus(String status) {
        return reservationRepository.findByStatus(status);
    }
    
    private void validateReservation(Reservation reservation) {
        if (reservation.getReservationDate().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot make reservation for past date");
        }
        if (reservation.getPartySize() <= 0) {
            throw new IllegalArgumentException("Party size must be greater than 0");
        }
    }

	@Override
	public List<Table> getAvailableTables(LocalDateTime dateTime, Integer duration, Integer capacity) {
		// TODO Auto-generated method stub
		return null;
	}
}
