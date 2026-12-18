package com.ltm.training.producthive.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ltm.training.producthive.dto.DealerAndAddressProjection;
import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Dealer;
import com.ltm.training.producthive.service.DealerService;

import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

/**
 * Author   :rajgs
 * Date     :3 Dec 2026
 * Time     :5:06:21 pm
 * Project  :product-restapi
 */


@RestController
@RequestMapping("/api")
public class DealerController {

	private final DealerService dealerService;

	public DealerController(DealerService dealerService) {
		super();
		this.dealerService = dealerService;
	}

	// http://localhost:8088/producthive/api/register-user
	@PostMapping("/register-user")
	public ResponseEntity<String> registerDealer(@Valid @RequestBody Dealer dealer) {

		try {
			Dealer savedDealer = dealerService.registerDealer(dealer);

			return ResponseEntity
					.status(HttpStatus.CREATED)
					.body("Dealer registered successfully with ID: "
							+ savedDealer.getId());

		} catch (Exception e) {

			return ResponseEntity
					.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Dealer registration failed: " + e.getMessage());
		}
	}
	
	/**
	 * http://localhost:8088/producthive/api/login-user
	 * Select body -> form-data and add two key-value pairs:
	 *	email: <dealer_email>
	 *	password: <dealer_password>
	 * 
	 * @RequestParam is used to extract query parameters, form parameters, 
	 * and even parts of multipart requests.
	 */
	@PostMapping("/login-user")
	public ResponseEntity<Boolean> loginUser(
			@RequestParam String email,
			@RequestParam String password) {
		return dealerService.loginUser(email, password);
	}
	
	@GetMapping("/dealers/by-last-name")
	public ResponseEntity<List<Dealer>> getDealerByLastName(
			@RequestParam String lname) {
		List<Dealer> dealers = dealerService.getDealerByLname(lname);
		return ResponseEntity.ok(dealers);
	}

	// Search dealer using lname AND phoneNo
	@GetMapping("/dealers/by-last-name-and-phone")
	public ResponseEntity<List<Dealer>> searchDealer(
	        @RequestParam String lname,
	        @RequestParam String phoneNo) {
		
		System.out.println(lname + " " + phoneNo);

	    List<Dealer> dealers = dealerService.searchDealer(lname, phoneNo);

	    if (dealers.isEmpty()) {
	        throw new ResourceNotFoundException(
	                "No Dealer found with lname: " + lname
	                + " and phoneNo: " + phoneNo);
	    }

	    return ResponseEntity.ok(dealers);
	}
	
	Logger logger=LoggerFactory.getLogger(DealerController.class);
	
	//http://localhost:8088/producthive/api/dealers
	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/dealers")
	public ResponseEntity<List<DealerAndAddressProjection>> getDealerInfo(){
		try {
			List<DealerAndAddressProjection> selectedFields=dealerService.getDealerInfo();
				logger.info("Dealer Information fetched Successfully");
			return ResponseEntity.ok(selectedFields);
		}catch(Exception e) {
			e.printStackTrace();
				logger.error("Dealer Information fetched UnSuccessfully");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}
}