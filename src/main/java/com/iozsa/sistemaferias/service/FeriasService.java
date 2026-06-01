package com.iozsa.sistemaferias.service;

import com.iozsa.sistemaferias.dto.FeriasRequest;
import com.iozsa.sistemaferias.model.Ferias;
import com.iozsa.sistemaferias.model.Funcionario;
import com.iozsa.sistemaferias.model.StatusFerias;
import com.iozsa.sistemaferias.repository.FeriasRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeriasService {
    private final FeriasRepository feriasRepository;
    private final FuncionarioService funcionarioService;

    public FeriasService(FeriasRepository feriasRepository, FuncionarioService funcionarioService) {
        this.feriasRepository = feriasRepository;
        this.funcionarioService = funcionarioService;
    }

    public List<Ferias> listar() {
        return feriasRepository.findAll();
    }

    public List<Ferias> listarPorFuncionario(Long funcionarioId) {
        return feriasRepository.findByFuncionarioId(funcionarioId);
    }

    public Ferias buscarPorId(Long id) {
        return feriasRepository.findById(id).orElseThrow(() -> new RuntimeException("Férias não encontrada"));
    }

    public Ferias agendar(FeriasRequest request) {
        if (request.getDataFim().isBefore(request.getDataInicio())) {
            throw new RuntimeException("Data final não pode ser menor que a data inicial");
        }
        Funcionario funcionario = funcionarioService.buscarPorId(request.getFuncionarioId());
        Ferias ferias = new Ferias();
        ferias.setFuncionario(funcionario);
        ferias.setDataInicio(request.getDataInicio());
        ferias.setDataFim(request.getDataFim());
        ferias.setObservacao(request.getObservacao());
        ferias.setStatus(StatusFerias.AGENDADA);
        return feriasRepository.save(ferias);
    }

    public Ferias alterarStatus(Long id, StatusFerias status) {
        Ferias ferias = buscarPorId(id);
        ferias.setStatus(status);
        return feriasRepository.save(ferias);
    }
}
