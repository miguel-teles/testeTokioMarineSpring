package io.github.miguelteles.testeTokioMarine.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ErroRespostaDTO {
    private Integer status;
    private String message;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<ErroCampoDTO> campos;

    public ErroRespostaDTO(Integer status, String message) {
        this.status = status;
        this.message = message;
    }
}
