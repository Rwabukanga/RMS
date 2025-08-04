package com.rms.rms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Staff;

@Repository
public interface StaffRepository extends JpaRepository<Staff, Long> {
    
    // Find staff by email
    Optional<Staff> findByEmail(String email);
    
    // Find staff by phone number
    //Optional<Staff> findByPhoneNumber(String phoneNumber);
    
    // Find staff by position
    //List<Staff> findByPosition(String position);
    
    // Find staff by first name
    List<Staff> findByFirstNameContainingIgnoreCase(String firstName);
    
    // Find staff by last name
    List<Staff> findByLastNameContainingIgnoreCase(String lastName);
    
    // Find active staff members
//    @Query("SELECT s FROM Staff s WHERE s.active = true")
//    List<Staff> findActiveStaff();
    
    // Find staff by full name
    @Query("SELECT s FROM Staff s WHERE " +
           "LOWER(CONCAT(s.firstName, ' ', s.lastName)) LIKE LOWER(CONCAT('%', :fullName, '%'))")
    List<Staff> findByFullNameContaining(@Param("fullName") String fullName);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Find staff by position and active status
    //List<Staff> findByPositionAndActive(String position, Boolean active);
}
