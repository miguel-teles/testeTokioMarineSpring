package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
public class LoginRQDTO {
    @NotEmpty
    private String login;
    @NotEmpty
    private String senha;
}
