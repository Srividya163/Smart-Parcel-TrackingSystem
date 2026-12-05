package com.Parceltrakcing.User_Service.Util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.Parceltrakcing.User_Service.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

class JwtUtilTest {
@Test
void testGenerateToken() {

    User user = new User();
    user.setUserId("USER123");
    user.setRole("CUSTOMER");

    JwtUtil jwtUtil = new JwtUtil(
            "secrete-key",
            86400000
    );

    String token = jwtUtil.generateToken(user);

    Claims claims = Jwts.parser()
            .verifyWith(Keys.hmacShaKeyFor(
                    Decoders.BASE64.decode("secret-key")
            ))
            .build()
            .parseSignedClaims(token)
            .getPayload();

    assertEquals("USER123", claims.getSubject());
    assertEquals("CUSTOMER", claims.get("role"));
    assertNotNull(claims.getExpiration());
}
}