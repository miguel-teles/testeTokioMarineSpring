package io.github.miguelteles.testeTokioMarine.domain.dto;

import io.github.miguelteles.testeTokioMarine.domain.dto.annotations.MaiorQueZero;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
public class SimularTaxaDTO {
    @NotNull(message = "Campo obrigatório")
    @MaiorQueZero
    private BigDecimal valor;
    @NotNull(message = "Campo obrigatório")
    private Date dataTransferencia;
}
