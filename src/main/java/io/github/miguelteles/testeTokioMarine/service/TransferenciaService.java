package io.github.miguelteles.testeTokioMarine.service;

import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaResponseDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;
import io.github.miguelteles.testeTokioMarine.exceptions.ContaInvalidaException;
import io.github.miguelteles.testeTokioMarine.repository.TransferenciaRepository;
import io.github.miguelteles.testeTokioMarine.service.calculadoraTaxa.CalculadoraTaxaService;
import io.github.miguelteles.testeTokioMarine.validators.transferencia.TransferenciaValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransferenciaService {

    private final TransferenciaRepository transferenciaRepository;
    private final ContaService contaService;
    private final CalculadoraTaxaService calculadoraTaxaService;
    private final TransferenciaValidator transferenciaValidator;

    @Transactional
    public TransferenciaResponseDTO agendar(TransferenciaDTO transferenciaDTO) {
        Conta contaOrigem = getContaLogada();
        Conta contaDestino = contaService.buscaPorId(transferenciaDTO.getContaDestino())
                .orElseThrow(() -> new ContaInvalidaException(transferenciaDTO.getContaDestino()));

        Transferencia transferencia = new Transferencia(contaOrigem, contaDestino, transferenciaDTO.getValor(), transferenciaDTO.getDataTransferencia());
        calculadoraTaxaService.aplicarTaxa(transferencia);
        transferenciaValidator.validaTransacao(transferencia, transferenciaDTO);
        transferenciaRepository.save(transferencia);

        return transferencia.toTransferenciaResponseDTO();
    }

    private Conta getContaLogada() {
        return (Conta) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public List<TransferenciaResponseDTO> listar() {
        return transferenciaRepository.findAllByContaWithConta(getContaLogada().getId()).stream()
                .map(Transferencia::toTransferenciaResponseDTO)
                .collect(Collectors.toList());
    }
}
