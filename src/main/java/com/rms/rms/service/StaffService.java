package com.rms.rms.service;

import java.util.List;
import java.util.Optional;

import com.rms.rms.domain.Staff;

public interface StaffService {
    
    // Basic CRUD operations
    Staff saveStaff(Staff staff);
    Optional<Staff> getStaffById(Long id);
    List<Staff> getAllStaff();
    Staff updateStaff(Staff staff);
    void deleteStaff(Long id);
    
    // Business specific methods
    Optional<Staff> findByEmail(String email);
    //List<Staff> getStaffByPosition(String position);
    //List<Staff> getActiveStaff();
    List<Staff> searchStaffByName(String name);
    boolean isEmailAvailable(String email);
    Staff authenticateStaff(String email, String password);
    void deactivateStaff(Long staffId);
    void activateStaff(Long staffId);
    //List<Staff> getStaffByPositionAndStatus(String position, Boolean active);
}
