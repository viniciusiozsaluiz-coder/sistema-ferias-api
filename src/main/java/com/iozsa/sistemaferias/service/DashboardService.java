package com.iozsa.sistemaferias.service;

import com.iozsa.sistemaferias.dto.DashboardResponse;
import com.iozsa.sistemaferias.model.StatusFerias;
import com.iozsa.sistemaferias.repository.FeriasRepository;
import com.iozsa.sistemaferias.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class DashboardService {
    private final FuncionarioRepository funcionarioRepository;
    private final FeriasRepository feriasRepository;

    public DashboardService(FuncionarioRepository funcionarioRepository, FeriasRepository feriasRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.feriasRepository = feriasRepository;
    }

    public DashboardResponse resumo() {
        LocalDate hoje = LocalDate.now();
        return new DashboardResponse(
                funcionarioRepository.countByAtivoTrue(),
                feriasRepository.countByStatus(StatusFerias.AGENDADA),
                feriasRepository.countByStatus(StatusFerias.EM_ANDAMENTO),
                feriasRepository.countByDataInicioBetween(hoje, hoje.plusDays(30))
        );
    }
}
