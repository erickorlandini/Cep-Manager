package cep_manager.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CepLogEvent {
    private String cepConsultado;
    private LocalDateTime dataHoraConsulta;
    private CepResponseDTO payloadRetornado;
}
