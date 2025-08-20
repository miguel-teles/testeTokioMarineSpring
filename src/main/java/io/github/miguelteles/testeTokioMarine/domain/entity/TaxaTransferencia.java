package io.github.miguelteles.testeTokioMarine.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.math.BigDecimal;


@Entity
@Table
@Data
@NoArgsConstructor
public class TaxaTransferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Integer diferencaDataMinimo;

    @Column(nullable = false)
    private Integer diferencaDataMaximo;

    @Column(nullable = false)
    private BigDecimal valorFixo;

    @Column(nullable = false)
    private BigDecimal taxa;

    public TaxaTransferencia(Integer diferencaDataMinimo, Integer diferencaDataMaximo, BigDecimal valorFixo, BigDecimal taxa) {
        this.diferencaDataMinimo = diferencaDataMinimo;
        this.diferencaDataMaximo = diferencaDataMaximo;
        this.valorFixo = valorFixo;
        this.taxa = taxa;
    }
}
