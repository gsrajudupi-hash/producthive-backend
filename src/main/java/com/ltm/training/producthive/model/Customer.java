package com.ltm.training.producthive.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :4:53:24 pm
 * Project  :product-restapi
 */

@Entity
@Table(name="customers")
@Data
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;

	private String customerName;
	private String email;
	private String phoneNo;
	private String accountType;

	// Customer photograph
	private String photoName;
	private String photoType;

	//Lob for storing large binary data (e.g., images, documents)
	@Lob
	@JsonIgnore
	@Column(columnDefinition = "LONGBLOB") //MySQL column type for large binary data
	private byte[] photoData;

	// Aadhaar PDF document
	private String aadhaarFileName;
	private String aadhaarFileType;

	@Lob
	@JsonIgnore
	@Column(columnDefinition = "LONGBLOB")
	private byte[] aadhaarData;


}
