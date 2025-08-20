package io.github.miguelteles.testeTokioMarine.service.calculadoraTaxa;

import io.github.miguelteles.testeTokioMarine.domain.entity.TaxaTransferencia;
import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;
import io.github.miguelteles.testeTokioMarine.service.determinaTaxaTransferencia.TaxaTransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class CalculadoraTaxaPorDataService implements CalculadoraTaxaService {

    private final TaxaTransferenciaService taxaTransferenciaService;

    @Override
    @Transactional(propagation = Propagation.SUPPORTS)
    public void aplicarTaxa(Transferencia transferencia) {
        TaxaTransferencia taxaTransferencia = taxaTransferenciaService.buscarTaxaTransferenciaPorAntecedencia(transferencia);

        BigDecimal taxa = BigDecimal.ZERO;
        if (!taxaTransferencia.getTaxa().equals(BigDecimal.ZERO)) {
            taxa = taxa.add(transferencia.getValor().multiply(taxaTransferencia.getTaxa().divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)));
        }
        taxa = taxa.add(taxaTransferencia.getValorFixo());
        transferencia.setTaxa(taxa);
    }
}
