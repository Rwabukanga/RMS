package com.rms.rms.service;

import java.util.List;
import java.util.Optional;

import com.rms.rms.domain.Customer;

public interface CustomerService {
    
    // Basic CRUD operations
    Customer saveCustomer(Customer customer);
    Optional<Customer> getCustomerById(Long id);
    List<Customer> getAllCustomers();
    Customer updateCustomer(Customer customer);
    void deleteCustomer(Long id);
    
    // Business specific methods
    Optional<Customer> findByEmail(String email);
//    Optional<Customer> findByPhoneNumber(String phoneNumber);
    List<Customer> searchCustomersByName(String name);
    boolean isEmailAvailable(String email);
    boolean isPhoneNumberAvailable(String phoneNumber);
    Customer registerNewCustomer(Customer customer);
    List<Customer> getCustomersByNamePattern(String namePattern);
	Optional<Customer> findByPhone(String phoneNumber);
}
