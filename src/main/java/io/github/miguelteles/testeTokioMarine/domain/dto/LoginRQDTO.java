package io.github.miguelteles.testeTokioMarine.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRQDTO {
    @NotEmpty
    private String login;
    @NotEmpty
    private String senha;
}
