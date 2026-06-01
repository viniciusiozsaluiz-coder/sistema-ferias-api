package com.iozsa.sistemaferias.repository;

import com.iozsa.sistemaferias.model.Ferias;
import com.iozsa.sistemaferias.model.StatusFerias;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface FeriasRepository extends JpaRepository<Ferias, Long> {
    List<Ferias> findByFuncionarioId(Long funcionarioId);
    long countByStatus(StatusFerias status);
    long countByDataInicioBetween(LocalDate inicio, LocalDate fim);
}
