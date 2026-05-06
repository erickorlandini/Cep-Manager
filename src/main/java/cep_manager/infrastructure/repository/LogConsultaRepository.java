package cep_manager.infrastructure.repository;

import cep_manager.domain.entity.LogConsulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LogConsultaRepository extends JpaRepository<LogConsulta, UUID> {
}
