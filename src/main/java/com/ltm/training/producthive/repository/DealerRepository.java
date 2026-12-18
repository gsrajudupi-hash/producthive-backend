package com.ltm.training.producthive.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.model.Dealer;

/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :4:55:06 pm
 * Project  :product-restapi
*/

public interface DealerRepository extends JpaRepository<Dealer, Long> {
	
	/*
	 * Custom method to find dealer by email. (non id field) 
	 * This method will be implemented by Spring Data JPA automatically based on the 
	 * method name.
	 */
	Optional<Dealer> findByEmail(String email);
	
	List<Dealer> findByLnameIgnoreCase(String lname);
	
	List<Dealer> findByLnameAndPhoneNo(String lname, String phoneNo);
	
	@Query("""
		  SELECT new com.ltm.training.producthive.dto.DealerAndAddressProjection(
			d.id, d.fname, d.lname, d.phoneNo, d.email, a.street, a.city, a.pincode)
			 FROM Dealer d JOIN d.address a
			""")
	List<DealerAndAddressProjection> findSelectedFieldsFromDealerAndAddress();
	
	 boolean existsByEmail(String email);
}