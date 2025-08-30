package br.com.ripplo.infrastructure.security.jwt;

import br.com.ripplo.modules.usuario.adapters.input.login.dto.request.LoginInputRequest;
import br.com.ripplo.modules.usuario.adapters.input.login.dto.response.LoginInputResponse;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public LoginInputResponse geraTokenJwt(LoginInputRequest loginInputRequest) {

        Date momentoCriacaoTokenJwt = new Date();
        Date momentoExpiracaoTokenJwt = new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10);

        String tokenJwt =
                Jwts.builder()
                        .subject(loginInputRequest.email())
                        .issuedAt(momentoCriacaoTokenJwt)
                        .expiration(momentoExpiracaoTokenJwt)
                        .signWith(getSigningKey())
                        .compact();

        return new LoginInputResponse(
                momentoCriacaoTokenJwt,
                momentoExpiracaoTokenJwt,
                "Bearer " + tokenJwt
        );
    }

    public boolean validaToken(String token, UserDetails userDetails) {
        final String username = extraiNomeDoUsuarioDoToken(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpirado(token);
    }

    public String extraiNomeDoUsuarioDoToken(String token) {
        return extraiClaims(token, Claims::getSubject);
    }

    private boolean isTokenExpirado(String token) {
        return extraiClaims(token, Claims::getExpiration).before(new Date());
    }

    private <T> T extraiClaims(String token, Function<Claims, T> claimsResolver) {

        final Claims claims = Jwts.parser()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claimsResolver.apply(claims);
    }
}
