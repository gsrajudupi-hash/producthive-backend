package com.ltm.training.producthive.security;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :5:11:43 pm
 * Project  :product-restapi
*/

@Service
public class JwtBlackListService {
	
	private final Set<String> blacklistedTokens = ConcurrentHashMap.newKeySet();

    public void blacklistToken(String token) {
        blacklistedTokens.add(token);
    }

    public boolean isBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }

}
