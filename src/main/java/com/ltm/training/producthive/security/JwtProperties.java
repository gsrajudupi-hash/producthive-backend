package com.ltm.training.producthive.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :3:09:13 pm
 * Project  :product-restapi
*/

@ConfigurationProperties(prefix = "app.jwt")
public record JwtProperties(
		String secret,
		long expirationMs
		) {

}
