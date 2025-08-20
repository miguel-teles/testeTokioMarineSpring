package io.github.miguelteles.testeTokioMarine.service;

import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;


@Service
@RequiredArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;

    @Transactional(propagation = Propagation.SUPPORTS)
    public Optional<Conta> buscaPorId(Long id) {
        return contaRepository.findById(id);
    }

}
