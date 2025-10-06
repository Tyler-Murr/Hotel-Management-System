package com.otu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import com.otu.model.Customer;
import com.otu.service.CustomerService;

@Controller
public class CustomerController {
	
	private final CustomerService customerService;

    @Autowired
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }
    
    
    @GetMapping(value = "/index")
    public String home() {
    	return"index";
    }
    
    @GetMapping("/customers")
    public String showCustomerForm(Model model) {
        model.addAttribute("customer", new Customer()); // Assuming Customer is your model class
        return "customers"; 
    }
    
    @PostMapping(value = "/processAddCustomer")
    public String processAddCustomer(@ModelAttribute("customer") Customer customer, Model model) {
    	
    	
    	
    	Customer savedCustomer = customerService.save(customer);
    	
    	if(savedCustomer != null) {
    		System.out.println("Saved customer: " + savedCustomer);
    	}
        
        return "redirect:/customers";
    }
    
    @GetMapping("/viewcustomer")
    public String getAllCustomers(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        for (Customer customer: customers) {
        	System.out.println("Saved customer: " + customer);
        }
        model.addAttribute("customers", customers);
        return "customer-list";
        
    }
    
    

}
