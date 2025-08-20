package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErroCampoDTO {
    private String campo;
    private String erro;
}
