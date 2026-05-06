package cep_manager.controller;

import cep_manager.domain.CepResponseDTO;
import cep_manager.service.CepService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/ceps")
@RequiredArgsConstructor
public class CepController {

    private final CepService cepService;

    @GetMapping("/{cep}")
    public ResponseEntity<CepResponseDTO> consultarCep(@PathVariable("cep") String cep) {
        log.info("Requisição recebida via REST para o CEP: {}", cep);

        CepResponseDTO response = cepService.consultarCep(cep);

        return ResponseEntity.ok(response);
    }
}
