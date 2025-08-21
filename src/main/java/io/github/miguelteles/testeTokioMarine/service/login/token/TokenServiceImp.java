package io.github.miguelteles.testeTokioMarine.service.login.token;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRSDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.exceptions.LoginException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenServiceImp implements TokenService {
    @Value("${api.security.token.secret}")
    private String secret;

    private Algorithm algorithm;

    public LoginRSDTO gerarToken(Conta conta) {
        try {
            Integer EXPIRES_IN_SECONDS = 3600;
            return new LoginRSDTO(JWT.create()
                    .withIssuer("xquote-back")
                    .withSubject(conta.getLogin())
                    .withExpiresAt(definirExpiracaoToken(EXPIRES_IN_SECONDS))
                    .sign(algorithm),
                    EXPIRES_IN_SECONDS,
                    conta.toDTO());
        } catch (JWTCreationException ex) {
            throw new RuntimeException("Erro ao criar token", ex); //dps melhorar essa exception
        }
    }

    /**
     * @return Retorna o login do usuário do token
     *
     **/
    public String validarToken(String token) {
        try {
            return JWT.require(algorithm)
                    .withIssuer("xquote-back")
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (TokenExpiredException ex) {
            throw ex;
        } catch (JWTVerificationException ex) {
            return "";
        }
    }

    public Instant definirExpiracaoToken(Integer expiracaoIn) {
        return LocalDateTime.now().toInstant(ZoneOffset.of("-03:00")).plusSeconds(expiracaoIn);
    }

    @PostConstruct
    //postConstruct porque se não o @Value fica nulo caso monte o algorith antes de o spring injetar o valor
    public Algorithm getAlgorithm() {
        if (this.algorithm == null) {
            this.algorithm = Algorithm.HMAC256(secret);
        }
        return algorithm;
    }
}
