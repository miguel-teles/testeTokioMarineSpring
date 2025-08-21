package io.github.miguelteles.testeTokioMarine.domain.entity;

import io.github.miguelteles.testeTokioMarine.domain.dto.ContaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaResponseDTO;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Date;


@Entity
@Table
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_origem", nullable = false)
    private Conta contaOrigem;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_destino", nullable = false)
    private Conta contaDestino;

    @Column(nullable = false)
    private BigDecimal valor;

    @Column(nullable = false)
    private BigDecimal taxa;

    @Column(name = "data_transferencia", nullable = false)
    private Date dataTransferencia;

    @CreatedDate
    @Column(name = "data_criacao", nullable = false)
    private Date dataCriacao;

    public Transferencia(Conta contaOrigem,
                         Conta contaDestino,
                         BigDecimal valor,
                         Date dataTransferencia) {
        this.contaOrigem = contaOrigem;
        this.contaDestino = contaDestino;
        this.valor = valor;
        this.dataTransferencia = dataTransferencia;
        this.dataCriacao = new Date();
    }

    public TransferenciaResponseDTO toTransferenciaResponseDTO() {
        return new TransferenciaResponseDTO(determinaContaOrigemDTO(),
                determinaContaDestinoDTO(),
                this.valor.doubleValue(),
                this.taxa.doubleValue(),
                this.dataTransferencia,
                this.dataCriacao);
    }

    private ContaDTO determinaContaDestinoDTO() {
        ContaDTO contaDestino = null;
        if (this.contaDestino != null) {
            contaDestino = new ContaDTO(this.contaDestino);
        }
        return contaDestino;
    }

    private ContaDTO determinaContaOrigemDTO() {
        ContaDTO contaOrigem = null;
        if (this.contaOrigem != null) {
            contaOrigem = new ContaDTO(this.contaOrigem);
        }
        return contaOrigem;
    }
}
