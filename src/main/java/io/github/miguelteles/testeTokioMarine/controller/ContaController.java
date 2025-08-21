package io.github.miguelteles.testeTokioMarine.controller;

import io.github.miguelteles.testeTokioMarine.domain.dto.ContaDTO;
import io.github.miguelteles.testeTokioMarine.service.conta.ContaService;
import io.github.miguelteles.testeTokioMarine.service.conta.ContaServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @GetMapping
    public ResponseEntity<List<ContaDTO>> listar() {
        return ResponseEntity.ok(contaService.buscarTodos());
    }
}
