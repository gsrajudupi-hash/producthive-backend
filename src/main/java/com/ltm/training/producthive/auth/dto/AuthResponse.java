package com.ltm.training.producthive.auth.dto;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :4:02:40 pm
 * Project  :product-restapi
*/

public record AuthResponse(
		String token,
		String tokenType,
		long expiresIn
		) {

}
