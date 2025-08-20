package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferenciaResponseDTO {
    private ContaDTO contaOrigem;
    private ContaDTO contaDestino;
    private Double valor;
    private Double taxa;
    private Date dataTransferencia;
    private Date dataCriacao;
}
