package io.github.miguelteles.testeTokioMarine.service.conta;

import io.github.miguelteles.testeTokioMarine.domain.dto.ContaDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ContaServiceImp implements ContaService{

    private final ContaRepository contaRepository;

    @Transactional(propagation = Propagation.SUPPORTS)
    public Optional<Conta> buscaPorId(Long id) {
        return contaRepository.findById(id);
    }

    public List<ContaDTO> buscarTodos() {
        return contaRepository.findAllWhereContaValida(getContaLogada().getId()).stream()
                .map(c->new ContaDTO(c.getId(), c.getNome()))
                .collect(Collectors.toList());
    }

    public Conta getContaLogada() {
        return (Conta) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
