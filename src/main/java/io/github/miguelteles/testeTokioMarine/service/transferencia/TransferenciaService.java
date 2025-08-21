package io.github.miguelteles.testeTokioMarine.service.transferencia;

import io.github.miguelteles.testeTokioMarine.domain.dto.SimularTaxaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaResponseDTO;

import java.util.List;

public interface TransferenciaService {

    TransferenciaResponseDTO agendar(TransferenciaDTO transferenciaDTO);
    TransferenciaResponseDTO simulacao(SimularTaxaDTO simularTaxaDTO);
    List<TransferenciaResponseDTO> listar();
}
