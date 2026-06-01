package com.iozsa.sistemaferias.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class FeriasRequest {
    @NotNull
    private Long funcionarioId;
    @NotNull
    private LocalDate dataInicio;
    @NotNull
    private LocalDate dataFim;
    private String observacao;

    public Long getFuncionarioId() { return funcionarioId; }
    public void setFuncionarioId(Long funcionarioId) { this.funcionarioId = funcionarioId; }
    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
