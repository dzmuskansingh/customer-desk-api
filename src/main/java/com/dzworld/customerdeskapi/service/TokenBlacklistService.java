package com.dzworld.customerdeskapi.service;

import com.dzworld.customerdeskapi.entity.Otp;
import com.dzworld.customerdeskapi.repository.OtpRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenBlacklistService {

    @Value("${jwt.secret:mySecretKey}")
    private String secret;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    // In-memory store for active tokens per user (for demo purposes)
    // In production, use Redis or database
    private final Map<String, Set<String>> userActiveTokens = new ConcurrentHashMap<>();

    public boolean isTokenValidForUser(String token, String username) {
        try {
            // Extract token ID or create a unique identifier
            String tokenId = extractTokenId(token);
            
            // Check if token is valid for this user
            Set<String> userTokens = userActiveTokens.get(username);
            if (userTokens == null) {
                return false;
            }
            
            return userTokens.contains(tokenId);
        } catch (Exception e) {
            return false;
        }
    }

    public void addTokenForUser(String token, String username) {
        String tokenId = extractTokenId(token);
        userActiveTokens.computeIfAbsent(username, k -> ConcurrentHashMap.newKeySet()).add(tokenId);
        
        // Clean up old tokens (keep only last 5 tokens per user)
        Set<String> userTokens = userActiveTokens.get(username);
        if (userTokens.size() > 5) {
            List<String> tokensToRemove = new ArrayList<>(userTokens).subList(0, userTokens.size() - 5);
            tokensToRemove.forEach(userTokens::remove);
        }
    }

    public void removeTokenForUser(String token, String username) {
        String tokenId = extractTokenId(token);
        Set<String> userTokens = userActiveTokens.get(username);
        if (userTokens != null) {
            userTokens.remove(tokenId);
            if (userTokens.isEmpty()) {
                userActiveTokens.remove(username);
            }
        }
    }

    public void removeAllTokensForUser(String username) {
        userActiveTokens.remove(username);
    }

    private String extractTokenId(String token) {
        try {
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            
            // Use a combination of issued time and subject as token ID
            return claims.getSubject() + "_" + claims.getIssuedAt().getTime();
        } catch (Exception e) {
            // Fallback: use hash of token
            return String.valueOf(token.hashCode());
        }
    }

    // Clean up expired tokens periodically
    public void cleanupExpiredTokens() {
        for (Map.Entry<String, Set<String>> entry : userActiveTokens.entrySet()) {
            Set<String> tokens = entry.getValue();
            tokens.removeIf(tokenId -> {
                try {
                    String[] parts = tokenId.split("_");
                    if (parts.length == 2) {
                        long issuedTime = Long.parseLong(parts[1]);
                        // Remove tokens older than 1 hour
                        return System.currentTimeMillis() - issuedTime > 3600000;
                    }
                    return true;
                } catch (Exception e) {
                    return true;
                }
            });
            
            if (tokens.isEmpty()) {
                userActiveTokens.remove(entry.getKey());
            }
        }
    }
}
