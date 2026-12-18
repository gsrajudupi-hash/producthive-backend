package com.ltm.training.producthive.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :4:01:28 pm
 * Project  :product-restapi
 */

public record LoginRequest(
		@Email
		@NotBlank
		String email,

		@NotBlank
		String password

		) {

}
