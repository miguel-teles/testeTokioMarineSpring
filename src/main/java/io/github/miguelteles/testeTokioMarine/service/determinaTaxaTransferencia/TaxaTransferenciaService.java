package io.github.miguelteles.testeTokioMarine.service.determinaTaxaTransferencia;

import io.github.miguelteles.testeTokioMarine.domain.entity.TaxaTransferencia;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;

public interface TaxaTransferenciaService {

    TaxaTransferencia buscarTaxaTransferenciaPorAntecedencia(Transferencia transferencia);

}
