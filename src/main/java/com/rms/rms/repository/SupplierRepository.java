package com.rms.rms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.rms.rms.domain.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    
//    // Find supplier by company name
//    Optional<Supplier> findByCompanyName(String companyName);
//    
//    // Find suppliers by contact person
//    List<Supplier> findByContactPersonContainingIgnoreCase(String contactPerson);
//    
//    // Find suppliers by email
//    Optional<Supplier> findByEmail(String email);
//    
//    // Find suppliers by phone number
//    Optional<Supplier> findByPhoneNumber(String phoneNumber);
//    
//    // Find suppliers by address containing
//    List<Supplier> findByAddressContainingIgnoreCase(String address);
//    
//    // Find active suppliers
//    @Query("SELECT s FROM Supplier s WHERE s.active = true")
//    List<Supplier> findActiveSuppliers();
//    
//    // Find suppliers by company name containing
//    List<Supplier> findByCompanyNameContainingIgnoreCase(String companyName);
//    
//    // Check if company name exists
//    boolean existsByCompanyName(String companyName);
//    
//    // Check if email exists
//    boolean existsByEmail(String email);
}
