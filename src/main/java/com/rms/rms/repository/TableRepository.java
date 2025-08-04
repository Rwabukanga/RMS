//package com.rms.rms.repository;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import jakarta.persistence.Table;
//
//@Repository
//public interface TableRepository extends JpaRepository<Table, Long> {
//    
//    // Find tables by capacity
//    List<Table> findByCapacity(Integer capacity);
//    
//    // Find tables by minimum capacity
//    List<Table> findByCapacityGreaterThanEqual(Integer minCapacity);
//    
//    // Find tables by location
//    List<Table> findByLocation(String location);
//    
//    // Find available tables for a specific time period
//    @Query("SELECT t FROM Table t WHERE t.tableId NOT IN " +
//           "(SELECT r.table.tableId FROM Reservation r WHERE " +
//           "r.reservationDateTime BETWEEN :startTime AND :endTime)")
//    List<Table> findAvailableTablesForPeriod(@Param("startTime") LocalDateTime startTime, 
//                                           @Param("endTime") LocalDateTime endTime);
//    
//    // Find tables by capacity and location
//    List<Table> findByCapacityAndLocation(Integer capacity, String location);
//}
