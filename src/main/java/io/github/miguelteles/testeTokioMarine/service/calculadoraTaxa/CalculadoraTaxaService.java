package io.github.miguelteles.testeTokioMarine.service.calculadoraTaxa;

import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;

public interface CalculadoraTaxaService {

    void aplicarTaxa(Transferencia transferencia);

}
