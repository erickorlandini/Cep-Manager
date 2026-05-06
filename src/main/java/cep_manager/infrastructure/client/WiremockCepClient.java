package cep_manager.infrastructure.client;

import cep_manager.domain.CepResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "wiremockClient", url = "${wiremock.url}")
public interface WiremockCepClient {

    @GetMapping("/api/ceps/{cep}")
    CepResponseDTO buscarCep(@PathVariable("cep") String cep);
}
