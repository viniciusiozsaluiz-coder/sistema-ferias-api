package com.iozsa.sistemaferias.service;

import com.iozsa.sistemaferias.model.Funcionario;
import com.iozsa.sistemaferias.repository.FuncionarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FuncionarioService {
    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public List<Funcionario> listar(String busca) {
        if (busca == null || busca.isBlank()) return repository.findAll();
        return repository.findByNomeContainingIgnoreCaseOrMatriculaContainingIgnoreCase(busca, busca);
    }

    public Funcionario buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
    }

    public Funcionario salvar(Funcionario funcionario) {
        return repository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario dados) {
        Funcionario funcionario = buscarPorId(id);
        funcionario.setNome(dados.getNome());
        funcionario.setMatricula(dados.getMatricula());
        funcionario.setCargo(dados.getCargo());
        funcionario.setDataAdmissao(dados.getDataAdmissao());
        funcionario.setAtivo(dados.getAtivo());
        return repository.save(funcionario);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
