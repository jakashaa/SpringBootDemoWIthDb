package com.example.demo;

import java.math.BigInteger;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.PagingAndSortingRepository;


public interface VisaManagementRepo extends JpaRepository<CountryDetails, BigInteger>,
		JpaSpecificationExecutor<CountryDetails>, PagingAndSortingRepository<CountryDetails, BigInteger> {

//	List<CountryDetailsDTO> findAll();

}
