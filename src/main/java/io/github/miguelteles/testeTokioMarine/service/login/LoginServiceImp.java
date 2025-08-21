package io.github.miguelteles.testeTokioMarine.service.login;

import io.github.miguelteles.testeTokioMarine.domain.dto.LoginRQDTO;
import io.github.miguelteles.testeTokioMarine.exceptions.UsuarioNaoEncontradoException;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginServiceImp implements UserDetailsService, LoginService {

    private final ContaRepository contaRepository;

    @Override
    public void validarUsuario(LoginRQDTO loginRQDTO) {
        if (contaRepository.findByLogin(loginRQDTO.getLogin()) == null) {
            throw new UsuarioNaoEncontradoException("Usuário com login '" + loginRQDTO.getLogin() + "' não existe");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return contaRepository.findByLogin(username);
    }
}
