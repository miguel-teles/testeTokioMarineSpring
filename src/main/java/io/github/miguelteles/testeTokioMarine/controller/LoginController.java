package io.github.miguelteles.testeTokioMarine.controller;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRQDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRSDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.service.login.LoginService;
import io.github.miguelteles.testeTokioMarine.service.login.token.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final LoginService loginService;

    @PostMapping
    public ResponseEntity<LoginRSDTO> logar(@RequestBody @Valid LoginRQDTO loginRqDTO) {
        loginService.validarUsuario(loginRqDTO);
        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(loginRqDTO.getLogin(), loginRqDTO.getSenha());
        Authentication authenticate = this.authenticationManager.authenticate(usernamePassword);
        LoginRSDTO loginRS = tokenService.gerarToken((Conta) authenticate.getPrincipal());

        return ResponseEntity.ok(loginRS);
    }

}
