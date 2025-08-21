package io.github.miguelteles.testeTokioMarine.service.login;

import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import io.github.miguelteles.testeTokioMarine.service.login.token.TokenService;
import lombok.RequiredArgsConstructor;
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

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = pegaTokenDaRequisicao(request);
        if (token != null) {
            String user = tokenService.validarToken(token);
            UserDetails userDetails = contaRepository.findByLogin(user);
            UsernamePasswordAuthenticationToken userPasswordAuthorization = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(userPasswordAuthorization);
        }
        filterChain.doFilter(request, response);
    }

    private String pegaTokenDaRequisicao(HttpServletRequest request) {
        String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Bearer ")) {
            return authorization.replace("Bearer ", "");
        }
        return null;
    }
}
