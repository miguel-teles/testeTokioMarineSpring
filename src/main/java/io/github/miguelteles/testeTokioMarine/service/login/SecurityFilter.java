package io.github.miguelteles.testeTokioMarine.service.login;

import com.auth0.jwt.exceptions.TokenExpiredException;
import com.google.gson.Gson;
import io.github.miguelteles.testeTokioMarine.domain.dto.ErroRespostaDTO;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import io.github.miguelteles.testeTokioMarine.service.login.token.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@Component
@RequiredArgsConstructor
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenService tokenService;
    private final ContaRepository contaRepository;
    private final Gson gson;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = pegaTokenDaRequisicao(request);
        if (token != null) {
            try {
                validaToken(token);
            } catch (TokenExpiredException ex) {
                trataErroTokenExpirado(response);
                return;
            }
        }
        filterChain.doFilter(request, response);
    }

    private void validaToken(String token) {
        String user = tokenService.validarToken(token);
        UserDetails userDetails = contaRepository.findByLogin(user);
        UsernamePasswordAuthenticationToken userPasswordAuthorization = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(userPasswordAuthorization);
    }

    private void trataErroTokenExpirado(HttpServletResponse response) throws IOException {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType("application/json");
        response.getWriter().write(gson.toJson(new ErroRespostaDTO(HttpStatus.UNAUTHORIZED.value(), "Login expirado, favor logar novamente")));
    }

    private String pegaTokenDaRequisicao(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer ")) {
            return authorization.replace("Bearer ", "");
        }
        return null;
    }
}
