package io.github.miguelteles.testeTokioMarine.service.login;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRQDTO;

public interface LoginService {

    void validarUsuario(LoginRQDTO loginRQDTO);

}
