package com.iozsa.sistemaferias.repository;

import com.iozsa.sistemaferias.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    List<Funcionario> findByNomeContainingIgnoreCaseOrMatriculaContainingIgnoreCase(String nome, String matricula);
    long countByAtivoTrue();
}
