package io.github.miguelteles.testeTokioMarine.service.login.token;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRSDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;

public interface TokenService {

    LoginRSDTO gerarToken(Conta conta);
    String validarToken(String token);

}
