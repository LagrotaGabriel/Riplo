package br.com.ripplo.infrastructure.security;

import br.com.ripplo.infrastructure.exception.models.ErroApi;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.LocalDateTime;

@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        ErroApi erroApi = ErroApi.builder()
                .dataHora(LocalDateTime.now().toString())
                .statusHttp(HttpStatus.UNAUTHORIZED)
                .mensagemErro("Token expirado ou inválido. Realize login em sua conta para continuar.")
                .caminhoApi(request.getRequestURI())
                .build();

        String jsonResponse = new ObjectMapper().writeValueAsString(erroApi);
        response.getWriter().write(jsonResponse);
    }
}