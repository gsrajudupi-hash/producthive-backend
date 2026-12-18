package com.ltm.training.producthive.service;

import java.io.IOException;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.ltm.training.producthive.exception.ResourceNotFoundException;
import com.ltm.training.producthive.model.Customer;
import com.ltm.training.producthive.repository.CustomerRepository;

import jakarta.transaction.Transactional;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :5:01:14 pm
 * Project  :product-restapi
 * 
 * This service performs the following operations:
	- Upload customer information.
	- Validate image and PDF files.
	- Store file contents in MySQL.
	- Retrieve customer details.
	- Retrieve uploaded documents.
*/

@Service
public class CustomerService {
	
	private final CustomerRepository customerRepository;

	public CustomerService(CustomerRepository customerRepository) {
		super();
		this.customerRepository = customerRepository;
	}
	
	 // Register customer and upload KYC documents
    @Transactional
    public Customer registerCustomer(
            Customer customer,
            MultipartFile photo,
            MultipartFile aadhaar) throws IOException {

        // Validate and store customer photograph
        validateFile(photo, Set.of("image/jpeg", "image/png"), "Photo");

        customer.setPhotoName(photo.getOriginalFilename());
        customer.setPhotoType(photo.getContentType());
        customer.setPhotoData(photo.getBytes());

        // Validate and store Aadhaar PDF
        validateFile(aadhaar, Set.of("application/pdf"), "Aadhaar");

        customer.setAadhaarFileName(aadhaar.getOriginalFilename());
        customer.setAadhaarFileType(aadhaar.getContentType());
        customer.setAadhaarData(aadhaar.getBytes());

        return customerRepository.save(customer);
    }

    // Validate uploaded file
    private void validateFile(
            MultipartFile file,
            Set<String> allowedTypes,
            String documentName) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(
                    documentName + " file is required");
        }

        if (!allowedTypes.contains(file.getContentType())) {
            throw new IllegalArgumentException(
                    "Invalid file type for " + documentName);
        }

        if (file.getSize() > 5 * 1024 * 1024) {
            throw new IllegalArgumentException(
                    documentName + " file size cannot exceed 5 MB");
        }
    }

 // Get customer by ID
    public Customer getCustomerById(Long customerId) {

        return customerRepository.findById(customerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found with ID: " + customerId));
    }

    // Get all customers
    public java.util.List<Customer> getAllCustomers() {

        return customerRepository.findAll();
    }

}
