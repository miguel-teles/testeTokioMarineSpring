package io.github.miguelteles.testeTokioMarine.repository;

import io.github.miguelteles.testeTokioMarine.domain.entity.TaxaTransferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


public interface TaxaTransferenciaRepository extends JpaRepository<TaxaTransferencia, Long> {
    @Query("SELECT tt FROM TaxaTransferencia tt WHERE tt.diferencaDataMinimo <= ?1 and tt.diferencaDataMaximo >= ?1")
    Optional<TaxaTransferencia> findByDiasAntecedencia(Integer diasAntecedencia);
}
