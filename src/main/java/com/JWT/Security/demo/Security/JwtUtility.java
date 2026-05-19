package com.JWT.Security.demo.Security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Component
public class JwtUtility {

    private final String secretKey = "MySecretKeyMySecretKeyMySecretKeyMySecretKeyMySecretKey";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60;


//    private Key getSigninKey(){
//        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
//    }

    //If secret key is mentioned in application.properties

//    @Value("${jwt.secret}")
//    private String secretKey;
//    private Key getSigninKey(){
//        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secretKey));
//    }


    public String generateToken(UserDetails userDetails) {

       Map<String,Object> claims = new HashMap<>();
//       claims.put("roles",userDetails.getAuthorities()
//               .stream()
//               .map(GrantedAuthority::getAuthority)
//               .toList());

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(userDetails.getUsername())
                .signWith(SignatureAlgorithm.HS256,secretKey)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date((System.currentTimeMillis()) + EXPIRATION_TIME))
                .compact();

    }

    public Claims extractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


    public boolean validateToken(String token, UserDetails userDetails){
        return extractUsername(token).equals(userDetails.getUsername()) && !isExpired(token);
    }

    public boolean isExpired(String token){
        return extractClaims(token).getExpiration().before(new Date());
    }

    public String extractUsername(String token){
        return extractClaims(token).getSubject();
    }

    public Date expiry(String token){
        return extractClaims(token).getExpiration();
    }

    public static void main(String[] args){
        UserDetails userDetails = new User("yash","123", Set.of(new SimpleGrantedAuthority("ADMIN")));
        JwtUtility jwtUtility = new JwtUtility();
        String token = jwtUtility.generateToken(userDetails);
        System.out.println("Token:"+token);
        String username = jwtUtility.extractUsername(token);
        System.out.println("Username :"+username);
        boolean isExpired = jwtUtility.isExpired(token);
        System.out.println("Expired ??:"+isExpired);
        boolean valid = jwtUtility.validateToken(token, userDetails);
        System.out.println("Valid ??:"+valid);
        Date date = jwtUtility.expiry(token);
        System.out.println("Expiry :"+date);
    }
}
