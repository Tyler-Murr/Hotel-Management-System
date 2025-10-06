package com.otu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.otu.model.Customer;
import com.otu.model.ProvidedService;
import com.otu.model.Room;
import com.otu.service.ProvidedServiceService;

@Controller
public class ProvidedServiceController {
	
	private final ProvidedServiceService providedServiceService;

    @Autowired
    public ProvidedServiceController(ProvidedServiceService providedServiceService) {
        this.providedServiceService = providedServiceService;
    }
    
    @GetMapping(value = "/services")
    public String toCustumerPage(Model model) {
    	model.addAttribute("service",new ProvidedService());
    	return"services";
    }
    
    @PostMapping(value = "/processAddService")
    public String processAddService(@ModelAttribute("service") ProvidedService service, Model model) {
    	
    	ProvidedService savedService = providedServiceService.save(service);
    	
    	if(savedService != null) {
    		System.out.println("Saved service: " + savedService);
    	}
    	
        
        return "redirect:/services";
    }
    
    @GetMapping("/viewservice")
    public String getAllRooms(Model model) {
        List<ProvidedService> services = providedServiceService.getAllServices();
        for (ProvidedService service: services) {
        	System.out.println("Saved service: " + service);
        }
        model.addAttribute("services", services);
        return "service-list";
        
    }


}
