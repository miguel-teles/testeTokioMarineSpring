package io.github.miguelteles.testeTokioMarine;

import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import io.github.miguelteles.testeTokioMarine.domain.entity.TaxaTransferencia;
import io.github.miguelteles.testeTokioMarine.repository.ContaRepository;
import io.github.miguelteles.testeTokioMarine.repository.TaxaTransferenciaRepository;
import io.github.miguelteles.testeTokioMarine.service.TransferenciaService;
import io.github.miguelteles.testeTokioMarine.utils.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Component
@RequiredArgsConstructor
public class PopulaBanco {

    private final TransferenciaService transferenciaService;
    private final ContaRepository contaRepository;
    private final TaxaTransferenciaRepository taxaTransferenciaRepository;

    @PostConstruct
    @Transactional
    public void postConstruct() {
        populaTaxaTransferencia();

        Conta contaMiguel = new Conta("Miguel", "miguel", new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("1234"));
        Conta contaJoao = new Conta("João", "joao", new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("1234"));
        Conta contaMaria = new Conta("Maria", "maria", new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("1234"));

        contaRepository.saveAll(List.of(contaMiguel, contaJoao, contaMaria));

        TransferenciaDTO transferencia1 = new TransferenciaDTO(contaMaria.getId(), contaJoao.getId(), BigDecimal.valueOf(100), Utils.addDias(new Date(), 4));
        TransferenciaDTO transferencia2 = new TransferenciaDTO(contaMaria.getId(), contaMiguel.getId(), BigDecimal.valueOf(10), Utils.addDias(new Date(), 13));
        TransferenciaDTO transferencia3 = new TransferenciaDTO(contaJoao.getId(), contaMiguel.getId(), BigDecimal.valueOf(2000), Utils.addDias(new Date(), 24));
        transferenciaService.agendar(transferencia1);
        transferenciaService.agendar(transferencia2);
        transferenciaService.agendar(transferencia3);
    }

    @Transactional
    public void populaTaxaTransferencia() {
        taxaTransferenciaRepository.save(new TaxaTransferencia(0, 0, BigDecimal.valueOf(3), BigDecimal.valueOf(2.5)));
        taxaTransferenciaRepository.save(new TaxaTransferencia(1, 10, BigDecimal.valueOf(12), BigDecimal.valueOf(0.0)));
        taxaTransferenciaRepository.save(new TaxaTransferencia(11, 20, BigDecimal.ZERO, BigDecimal.valueOf(8.2)));
        taxaTransferenciaRepository.save(new TaxaTransferencia(21, 30, BigDecimal.ZERO, BigDecimal.valueOf(6.9)));
        taxaTransferenciaRepository.save(new TaxaTransferencia(31, 40, BigDecimal.ZERO, BigDecimal.valueOf(4.7)));
        taxaTransferenciaRepository.save(new TaxaTransferencia(41, 50, BigDecimal.ZERO, BigDecimal.valueOf(1.7)));
    }

}
