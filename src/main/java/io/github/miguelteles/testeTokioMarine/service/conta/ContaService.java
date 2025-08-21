package io.github.miguelteles.testeTokioMarine.service.conta;

import io.github.miguelteles.testeTokioMarine.domain.dto.ContaDTO;

import java.util.List;

public interface ContaService {
    List<ContaDTO> buscarTodos();
}
