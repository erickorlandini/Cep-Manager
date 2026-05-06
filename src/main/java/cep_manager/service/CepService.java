package cep_manager.service;

import cep_manager.domain.CepLogEvent;
import cep_manager.domain.CepResponseDTO;
import cep_manager.infrastructure.client.WiremockCepClient;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class CepService {

    private final WiremockCepClient cepClient;
    private final SqsTemplate sqsTemplate;

    @Value("${cloud.aws.sqs.queue-name}")
    private String queueName;

    public CepResponseDTO consultarCep(String cep) {
        log.info("Iniciando consulta para o CEP: {}", cep);

        CepResponseDTO response = cepClient.buscarCep(cep);

        CepLogEvent evento = CepLogEvent.builder()
                .cepConsultado(cep)
                .dataHoraConsulta(LocalDateTime.now())
                .payloadRetornado(response)
                .build();

        sqsTemplate.send(queueName, evento);
        log.info("Evento enviado para a fila SQS com sucesso.");

        return response;
    }
}
