package com.otu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otu.model.Customer;
import com.otu.repository.CustomerRepository;

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;

    @Autowired
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    
    public Customer save(Customer customer) {
    	Customer existingCustomer = customerRepository.findByName(customer.getName());
        if (existingCustomer != null) {
            // Handle duplicate name scenario, you may throw an exception, log an error, or handle it based on your application logic
            // For now, let's just return null to indicate failure
            return null;
        }
        return customerRepository.save(customer);
    }

	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		
		return customerRepository.findAll();
	}

	public void deleteAllCustomers() {
		// TODO Auto-generated method stub
		 customerRepository.deleteAll();
	}
	
	public Customer findCustomer(String name) {
		return customerRepository.findByName(name);
		
	}

}
