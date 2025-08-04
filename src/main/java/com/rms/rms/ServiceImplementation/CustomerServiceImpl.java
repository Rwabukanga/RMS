package com.rms.rms.ServiceImplementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rms.rms.domain.Customer;
import com.rms.rms.exception.CustomerNotFoundException;
import com.rms.rms.exception.DuplicateCustomerException;
import com.rms.rms.repository.CustomerRepository;
import com.rms.rms.service.CustomerService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerServiceImpl implements CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;
    
    @Override
    public Customer saveCustomer(Customer customer) {
        validateCustomerUniqueness(customer);
        return customerRepository.save(customer);
    }
    
    @Override
    @Transactional
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    @Override
    @Transactional
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    
    @Override
    public Customer updateCustomer(Customer customer) {
        if (customer.getCustomerId() == null || !customerRepository.existsById(customer.getCustomerId())) {
            throw new CustomerNotFoundException("Customer not found with id: " + customer.getCustomerId());
        }
        return customerRepository.save(customer);
    }
    
    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new CustomerNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
    
    @Override
    @Transactional
    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }
    
    @Override
    @Transactional
    public Optional<Customer> findByPhone(String phoneNumber) {
        return customerRepository.findByPhone(phoneNumber);
    }
    
    @Override
    @Transactional
    public List<Customer> searchCustomersByName(String name) {
        return customerRepository.findByFullNameContaining(name);
    }
    
    @Override
    @Transactional
    public boolean isEmailAvailable(String email) {
        return !customerRepository.existsByEmail(email);
    }
    
    @Override
    @Transactional
    public boolean isPhoneAvailable(String phoneNumber) {
        return !customerRepository.existsByPhone(phoneNumber);
    }
    
    @Override
    public Customer registerNewCustomer(Customer customer) {
        validateCustomerUniqueness(customer);
        return customerRepository.save(customer);
    }
    
    @Override
    @Transactional
    public List<Customer> getCustomersByNamePattern(String namePattern) {
        return customerRepository.findByFullNameContaining(namePattern);
    }
    
    private void validateCustomerUniqueness(Customer customer) {
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new DuplicateCustomerException("Customer with email " + customer.getEmail() + " already exists");
        }
        if (customerRepository.existsByPhone(customer.getPhone())) {
            throw new DuplicateCustomerException("Customer with phone number " + customer.getPhone() + " already exists");
        }
    }

	
}
