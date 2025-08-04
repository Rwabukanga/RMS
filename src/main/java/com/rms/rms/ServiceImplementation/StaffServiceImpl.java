package com.rms.rms.ServiceImplementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rms.rms.domain.Staff;
import com.rms.rms.exception.DuplicateStaffException;
import com.rms.rms.exception.StaffNotFoundException;
import com.rms.rms.repository.StaffRepository;
import com.rms.rms.service.StaffService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StaffServiceImpl implements StaffService {
    
    @Autowired
    private StaffRepository staffRepository;
    
    @Override
    public Staff saveStaff(Staff staff) {
        validateStaffUniqueness(staff);
        return staffRepository.save(staff);
    }
    
    @Override
    @Transactional
    public Optional<Staff> getStaffById(Long id) {
        return staffRepository.findById(id);
    }
    
    @Override
    @Transactional
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }
    
    @Override
    public Staff updateStaff(Staff staff) {
        if (staff.getStaffId() == null || !staffRepository.existsById(staff.getStaffId())) {
            throw new StaffNotFoundException("Staff not found with id: " + staff.getStaffId());
        }
        return staffRepository.save(staff);
    }
    
    @Override
    public void deleteStaff(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new StaffNotFoundException("Staff not found with id: " + id);
        }
        staffRepository.deleteById(id);
    }
    
    @Override
    @Transactional
    public Optional<Staff> findByEmail(String email) {
        return staffRepository.findByEmail(email);
    }
    
//    @Override
//    @Transactional
//    public List<Staff> getStaffByPosition(String position) {
//        return staffRepository.findByPosition(position);
//    }
    
//    @Override
//    @Transactional
//    public List<Staff> getActiveStaff() {
//        return staffRepository.findActiveStaff();
//    }
    
    @Override
    @Transactional
    public List<Staff> searchStaffByName(String name) {
        return staffRepository.findByFullNameContaining(name);
    }
    
    @Override
    @Transactional
    public boolean isEmailAvailable(String email) {
        return !staffRepository.existsByEmail(email);
    }
    
//    @Override
//    @Transactional(readOnly = true)
//    public Staff authenticateStaff(String email, String password) {
//        Optional<Staff> staff = staffRepository.findByEmail(email);
//        if (staff.isPresent() && staff.get().getPassword().equals(password)) {
//            return staff.get();
//        }
//        throw new StaffNotFoundException("Invalid email or password");
//    }
    
    @Override
    public void deactivateStaff(Long staffId) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new StaffNotFoundException("Staff not found"));
        staff.setIsActive(false);
        staffRepository.save(staff);
    }
    
    @Override
    public void activateStaff(Long staffId) {
        Staff staff = staffRepository.findById(staffId)
                .orElseThrow(() -> new StaffNotFoundException("Staff not found"));
        staff.setIsActive(true);
        staffRepository.save(staff);
    }
    
//    @Override
//    @Transactional
//    public List<Staff> getStaffByPositionAndStatus(String position, Boolean active) {
//        return staffRepository.findByPositionAndActive(position, active);
//    }
    
    private void validateStaffUniqueness(Staff staff) {
        if (staffRepository.existsByEmail(staff.getEmail())) {
            throw new DuplicateStaffException("Staff with email " + staff.getEmail() + " already exists");
        }
    }

	@Override
	public Staff authenticateStaff(String email, String password) {
		// TODO Auto-generated method stub
		return null;
	}
}
