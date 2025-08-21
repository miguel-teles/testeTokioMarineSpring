package io.github.miguelteles.testeTokioMarine.validators.transferencia;

import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;

public interface TransferenciaValidator {

    void validaTransacao(Transferencia transferencia, TransferenciaDTO transferenciaDTO);

}
