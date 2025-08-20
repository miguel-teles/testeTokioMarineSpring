package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferenciaListaItemDTO {
    private ContaDTO contaOrigem;
    private ContaDTO contaDestino;
    private BigDecimal valor;
    private BigDecimal taxa;
    private Date dataTransferencia;
}
