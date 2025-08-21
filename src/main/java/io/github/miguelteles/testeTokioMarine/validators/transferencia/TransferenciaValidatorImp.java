package io.github.miguelteles.testeTokioMarine.validators.transferencia;

import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;
import io.github.miguelteles.testeTokioMarine.exceptions.TransferenciaInvalidaException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransferenciaValidatorImp implements TransferenciaValidator{

    @Override
    public void validaTransacao(Transferencia transferencia, TransferenciaDTO transferenciaDTO) {
        if (transferencia.getContaOrigem().getId().equals(transferenciaDTO.getContaDestino())) {
            throw new TransferenciaInvalidaException("Conta de origem e de destino precisam ser diferentes!");
        }
    }
}
