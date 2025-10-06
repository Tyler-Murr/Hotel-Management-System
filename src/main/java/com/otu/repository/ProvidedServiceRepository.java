package com.otu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.otu.model.ProvidedService;

@Repository
public interface ProvidedServiceRepository extends JpaRepository<ProvidedService, Long>{
	
	ProvidedService findByName(String name);

}
