package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CountryCOntroller {
	
	@Autowired
	VisaManagementRepo visaManagementRepo;
	
	@GetMapping({"/", "/home","/countryDetails"})
	public List<CountryDetails> findAll(){
		return visaManagementRepo.findAll();
	}

}
