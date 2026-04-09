package com.quickcart.demo.security;

	import java.util.Date;
	import io.jsonwebtoken.io.Decoders;
	import io.jsonwebtoken.security.Keys;
	import javax.crypto.SecretKey;
	
	import org.springframework.beans.factory.annotation.Value;
	import org.springframework.stereotype.Service;
	
	import io.jsonwebtoken.Jwts;

	@Service
	public class JwtService {

		@Value("${jwt.secret}")
		private String secret;

		@Value("${jwt.expiration}")
		private long expiration;

		private SecretKey getKey() {
			byte[] keyBytes = Decoders.BASE64.decode(secret);
			return Keys.hmacShaKeyFor(keyBytes);
		}

		public String generateToken(String username) {

			return Jwts.builder().setSubject(username).setIssuedAt(new Date())
					.setExpiration(new Date(System.currentTimeMillis() + expiration)).signWith(getKey()).compact();
		}

		public String extractUsername(String token) {
			return Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token).getBody().getSubject();
			//return Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token).getPayload().getSubject();
		}

		public boolean isValid(String token) {

			try {
				//Jwts.parser().verifyWith(getKey()).build().parseSignedClaims(token);
				Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token);
				return true;
			} catch (Exception e) {
				return false;
			}
		}
	}

