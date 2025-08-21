package io.github.miguelteles.testeTokioMarine.repository;

import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;


public interface ContaRepository extends JpaRepository<Conta, Long> {
    UserDetails findByLogin(String login);

    @Query("SELECT c FROM Conta c WHERE c.id!=?1")
    List<Conta> findAllWhereContaValida(Long idConta);
}
