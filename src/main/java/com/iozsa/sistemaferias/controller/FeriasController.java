package com.iozsa.sistemaferias.controller;

import com.iozsa.sistemaferias.dto.FeriasRequest;
import com.iozsa.sistemaferias.model.Ferias;
import com.iozsa.sistemaferias.model.StatusFerias;
import com.iozsa.sistemaferias.service.FeriasService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ferias")
public class FeriasController {
    private final FeriasService service;

    public FeriasController(FeriasService service) {
        this.service = service;
    }

    @GetMapping
    public List<Ferias> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Ferias buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @GetMapping("/funcionario/{funcionarioId}")
    public List<Ferias> listarPorFuncionario(@PathVariable Long funcionarioId) {
        return service.listarPorFuncionario(funcionarioId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ferias agendar(@RequestBody @Valid FeriasRequest request) {
        return service.agendar(request);
    }

    @PatchMapping("/{id}/status")
    public Ferias alterarStatus(@PathVariable Long id, @RequestParam StatusFerias status) {
        return service.alterarStatus(id, status);
    }
}
