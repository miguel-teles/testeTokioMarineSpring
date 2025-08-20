package io.github.miguelteles.testeTokioMarine.repository;

import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;



public interface ContaRepository extends JpaRepository<Conta, Long> {
}
