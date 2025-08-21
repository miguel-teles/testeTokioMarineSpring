package io.github.miguelteles.testeTokioMarine.service.login;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRQDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRSDTO;

public interface LoginService {

    LoginRSDTO validarUsuario(LoginRQDTO loginRQDTO);

}
