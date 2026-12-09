package kr.co.zephyr.provider;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtProvider {
	
	@Value("${secretKey}")
	private String secretKey;
	
	private SecretKey getSigningKey() {
		try {
			byte[] keyBytes = MessageDigest.getInstance("SHA-256")
		            .digest(secretKey.getBytes(StandardCharsets.UTF_8));
			return Keys.hmacShaKeyFor(keyBytes);
		}catch(NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 algorithm not available",e);
		}
		
	}
	
	//생성
	public String create(String email) {
		
		Date expiredDate = Date.from(Instant.now().plus(1,ChronoUnit.HOURS));
				
		String jwt = Jwts.builder()
			//.signWith(SignatureAlgorithm.HS256,secretKey)
			//.setSubject(email).setIssuedAt(new Date()).setExpiration(expiredDate)
			.subject(email).issuedAt(new Date()).expiration(expiredDate)
			.signWith(getSigningKey())
			.compact();
		
		return jwt;
	}
	
	//검증
	public String validate(String jwt) {
		
		Claims claims = null;
		
		try {
			claims = Jwts.parser()
					//.setSigningKey(secretKey)
					//.parseClaimsJws(jwt)
					//.getBody();
					.verifyWith(getSigningKey())
					.build()
					.parseSignedClaims(jwt)
					.getPayload();
					
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
		return claims.getSubject();
	}
}
