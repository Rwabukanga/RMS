package com.rms.rms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
    // Find customer by email
    Optional<Customer> findByEmail(String email);
    
    // Find customer by phone number
    Optional<Customer> findByPhone(String phoneNumber);
    
    // Find customers by first name containing (case insensitive)
    List<Customer> findByFirstNameContainingIgnoreCase(String firstName);
    
    // Find customers by last name containing (case insensitive)
    List<Customer> findByLastNameContainingIgnoreCase(String lastName);
    
    // Find customers by full name
    @Query("SELECT c FROM Customer c WHERE " +
           "LOWER(CONCAT(c.firstName, ' ', c.lastName)) LIKE LOWER(CONCAT('%', :fullName, '%'))")
    List<Customer> findByFullNameContaining(@Param("fullName") String fullName);
    
    // Check if email exists
    boolean existsByEmail(String email);
    
    // Check if phone number exists
    boolean existsByPhone(String phoneNumber);
}
