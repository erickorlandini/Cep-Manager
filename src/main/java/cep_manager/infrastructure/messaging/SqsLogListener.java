package cep_manager.infrastructure.messaging;

import cep_manager.domain.CepLogEvent;
import cep_manager.domain.entity.LogConsulta;
import cep_manager.infrastructure.repository.LogConsultaRepository;
import io.awspring.cloud.sqs.annotation.SqsListener;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class SqsLogListener {

    private final LogConsultaRepository logRepository;

    @SqsListener("${cloud.aws.sqs.queue-name}")
    public void processarMensagemDeLog(CepLogEvent evento) {
        log.info("Mensagem consumida da fila SQS para o CEP: {}", evento.getCepConsultado());

        LogConsulta logConsulta = LogConsulta.builder()
                .cepConsultado(evento.getCepConsultado())
                .dataHoraConsulta(evento.getDataHoraConsulta())
                .payloadRetorno(evento.getPayloadRetornado())
                .build();

        logRepository.save(logConsulta);

        log.info("Log salvo com sucesso no banco de dados.");

    }
}
