package io.github.miguelteles.testeTokioMarine.controller;

import io.github.miguelteles.testeTokioMarine.domain.dto.SimularTaxaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaDTO;
import io.github.miguelteles.testeTokioMarine.domain.dto.TransferenciaResponseDTO;
import io.github.miguelteles.testeTokioMarine.service.transferencia.TransferenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/transferencias")
@RequiredArgsConstructor
public class TransferenciaController {

    private final TransferenciaService transferenciaService;

    @PostMapping
    public ResponseEntity<TransferenciaResponseDTO> agendar(@RequestBody @Valid TransferenciaDTO transferenciaDTO) {
        return ResponseEntity.ok(transferenciaService.agendar(transferenciaDTO));
    }

    @PostMapping
    @RequestMapping("/simulacao")
    public ResponseEntity<TransferenciaResponseDTO> simular(@RequestBody @Valid SimularTaxaDTO simularTaxaDTO) {
        return ResponseEntity.ok(transferenciaService.simulacao(simularTaxaDTO));
    }

    @GetMapping
    public ResponseEntity<List<TransferenciaResponseDTO>> listarTransferencias() {
        return ResponseEntity.ok(transferenciaService.listar());
    }

}
