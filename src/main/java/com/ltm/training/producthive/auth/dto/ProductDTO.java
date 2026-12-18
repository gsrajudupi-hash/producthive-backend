package com.ltm.training.producthive.auth.dto;

/**
 * Author   :rajgs
 * Date     :18 Dec 2026
 * Time     :4:04:25 pm
 * Project  :product-restapi
*/

public record ProductDTO(
		Long id,
		String name,
		String brand,
		String madeIn, 
		float price) {

}
