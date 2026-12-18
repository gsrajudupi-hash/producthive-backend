package com.ltm.training.producthive.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Address;
import com.ltm.training.producthive.model.Dealer;
import com.ltm.training.producthive.repository.DealerRepository;

/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :4:57:17 pm
 * Project  :product-restapi
*/

@Service
public class DealerService {

	private final DealerRepository dealerRepository;

	public DealerService(DealerRepository dealerRepository) {
		this.dealerRepository = dealerRepository;
	}

	@Transactional
	public Dealer registerDealer(Dealer dealer) {
		Address address = dealer.getAddress();

		if (address != null) {
			// Set the bidirectional relationship
			address.setDealer(dealer);
			dealer.setAddress(address);
		}

		return dealerRepository.save(dealer);
	}

	public ResponseEntity<Boolean> loginUser(String email, String password) {
		Dealer dealer = dealerRepository.findByEmail(email) //Invokes custom method
				.orElseThrow(() -> new ResourceNotFoundException("Dealer not found with email: " + email));

		if (!dealer.getPassword().equals(password)) {
			return ResponseEntity.ok(false);
		}

		return ResponseEntity.ok(true);
	}

	public List<Dealer> getDealerByLname(String lname) {
		List<Dealer> dealers = dealerRepository.findByLnameIgnoreCase(lname);
		if (dealers.isEmpty()) {
			throw new ResourceNotFoundException("No dealers found with last name: " + lname);
		}
		return dealers;
	}

	// Search using both lname AND phoneNo
    public List<Dealer> searchDealer(String lname, String phoneNo) {

        return dealerRepository.findByLnameAndPhoneNo(lname, phoneNo);
    }
    
    public List<DealerAndAddressProjection> getDealerInfo() {
		return dealerRepository.findSelectedFieldsFromDealerAndAddress(); //Invokes Custom Query method
	}
    

}