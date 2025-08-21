package io.github.miguelteles.testeTokioMarine.repository;

import io.github.miguelteles.testeTokioMarine.domain.entity.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface TransferenciaRepository extends JpaRepository<Transferencia, Long> {
    @Query("SELECT t FROM Transferencia t " +
            "WHERE t.contaOrigem.id=?1")
    List<Transferencia> findAllByContaWithConta(Long contaId);
}
