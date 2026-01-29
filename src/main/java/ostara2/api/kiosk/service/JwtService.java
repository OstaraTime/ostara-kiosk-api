package ostara2.api.kiosk.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtService {

    private final SecretKey key;
    private final String issuer;

    public JwtService(
//            @Value("${ostara.jwt.secret}") String secret,
//            @Value("${ostara.jwt.issuer}") String issuer
            @Value("${OSTARA_JWT_SECRET}") String secret
    ) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes());
        this.issuer = "ostara";
    }

    public Claims parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String create(Map<String, Object> claims) {
        return Jwts.builder()
                .setIssuer(issuer)
                .setClaims(claims)
                .setIssuedAt(new Date())
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
}





/*

package ostara2.api.kiosk.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component
public class JwtService {

    private final SecretKey key;

    public JwtService() {
        // same secret you used before
//        this.key = Keys.hmacShaKeyFor(Main.getJWTSecret().getBytes());
        this.key = "blalba"
    }

    public Claims parse(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String create(Map<String, Object> claims) {
        return Jwts.builder()
                .setIssuer(Main.getJWTIssuer())
                .setClaims(claims)
                .setIssuedAt(new Date())
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
}



*/


