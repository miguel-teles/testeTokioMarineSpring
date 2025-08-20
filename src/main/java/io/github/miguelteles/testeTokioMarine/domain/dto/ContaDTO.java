package io.github.miguelteles.testeTokioMarine.domain.dto;

import io.github.miguelteles.testeTokioMarine.domain.entity.Conta;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Data
@AllArgsConstructor
@NoArgsConstructor
public class ContaDTO {
    private Long id;
    private String nome;

    public ContaDTO(Conta conta) {
        this.id = conta.getId();
        this.nome = conta.getNome();
    }
}
