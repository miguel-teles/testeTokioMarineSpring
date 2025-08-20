package io.github.miguelteles.testeTokioMarine.service.determinaTaxaTransferencia;

import io.github.miguelteles.testeTokioMarine.domain.entity.TaxaTransferencia;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;
import io.github.miguelteles.testeTokioMarine.exceptions.TransferenciaInvalidaException;
import io.github.miguelteles.testeTokioMarine.repository.TaxaTransferenciaRepository;
import io.github.miguelteles.testeTokioMarine.utils.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;

@Service
@RequiredArgsConstructor
//criei uma interface aqui para caso esta classe pegue as informações das TaxaTransferência de outra maneira, como via um WebService ou outro jeito
public class TaxaTransferenciaServiceImp implements  TaxaTransferenciaService {

    private final TaxaTransferenciaRepository taxaTransferenciaRepository;

    @Override
    @Transactional(propagation = Propagation.SUPPORTS)
    public TaxaTransferencia buscarTaxaTransferenciaPorAntecedencia(Transferencia transferencia) {
        return taxaTransferenciaRepository.findByDiasAntecedencia(Utils.diferencaEmDias(transferencia.getDataTransferencia(), transferencia.getDataCriacao())).
                orElseThrow(() -> new TransferenciaInvalidaException("Data de agendamento é além do permitido"));
    }
}
