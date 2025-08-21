package io.github.miguelteles.testeTokioMarine.service.login;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRQDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRSDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.exceptions.UsuarioNaoEncontradoException;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import io.github.miguelteles.testeTokioMarine.service.login.token.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImp implements LoginService {

    private final ContaRepository contaRepository;
    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;

    @Override
    public LoginRSDTO validarUsuario(LoginRQDTO loginRQDTO) {
        validaExistenciaUsuario(loginRQDTO);
        UsernamePasswordAuthenticationToken usernamePassword = new UsernamePasswordAuthenticationToken(loginRQDTO.getLogin(), loginRQDTO.getSenha());
        Authentication authenticate = this.authenticationManager.authenticate(usernamePassword);
        return tokenService.gerarToken((Conta) authenticate.getPrincipal());
    }

    private void validaExistenciaUsuario(LoginRQDTO loginRQDTO) {
        if (contaRepository.findByLogin(loginRQDTO.getLogin()) == null) {
            throw new UsuarioNaoEncontradoException("Usuário com login '" + loginRQDTO.getLogin() + "' não existe");
        }
    }
}
