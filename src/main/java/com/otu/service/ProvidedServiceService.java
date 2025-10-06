package com.otu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.otu.model.ProvidedService;
import com.otu.repository.ProvidedServiceRepository;

@Service
public class ProvidedServiceService {
	
	private final ProvidedServiceRepository providedServiceRepository;

    @Autowired
    public ProvidedServiceService(ProvidedServiceRepository providedServiceRepository) {
        this.providedServiceRepository = providedServiceRepository;
    }
    public ProvidedService save(ProvidedService service) {
        // Check if a service with the given name already exists
        ProvidedService existingService = providedServiceRepository.findByName(service.getName());
        if (existingService != null) {
            // If a service with the same name already exists, return null or handle the error as needed
            return null;
        }
        // If the service with the given name doesn't exist, save it
        return providedServiceRepository.save(service);
    }

    public List<ProvidedService> getAllServices() {
    	
    	
        return providedServiceRepository.findAll();
    }
    
    

}
