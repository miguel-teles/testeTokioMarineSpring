package io.github.miguelteles.testeTokioMarine.domain.dto;

import io.github.miguelteles.testeTokioMarine.domain.dto.annotations.MaiorQueZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransferenciaDTO {

    @NotNull(message = "Campo obrigatório")
    private Long contaOrigem;
    @NotNull(message = "Campo obrigatório")
    private Long contaDestino;
    @NotNull(message = "Campo obrigatório")
    @MaiorQueZero
    private BigDecimal valor;
    @NotNull(message = "Campo obrigatório")
    private Date dataTransferencia;

}
