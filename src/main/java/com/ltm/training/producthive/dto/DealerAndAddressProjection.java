package com.ltm.training.producthive.dto;

/**
 * Author   :rajgs
 * Date     :4 Dec 2026
 * Time     :12:28:45 pm
 * Project  :product-restapi
 * 
 * DTO (Data Transfer Object) to hold the projection of Dealer and Address fields.
*/

public record DealerAndAddressProjection(
		Long id,
        String fname,
        String lname,
        String phoneNo,
        String email,
        String street,
        String city,
        int pincode	
		) {

}
