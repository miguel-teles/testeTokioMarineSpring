package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRSDTO {
    private String token;
    private Integer expiresIn;
    private ContaDTO conta;
}
