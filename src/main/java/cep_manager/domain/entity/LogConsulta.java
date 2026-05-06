package cep_manager.domain.entity;

import cep_manager.domain.CepResponseDTO;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_log_consulta")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LogConsulta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "cep_consultado", nullable = false, length = 9)
    private String cepConsultado;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHoraConsulta;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload_retorno", columnDefinition = "jsonb")
    private CepResponseDTO payloadRetorno;
}
