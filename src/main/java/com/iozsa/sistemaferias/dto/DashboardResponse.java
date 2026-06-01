package com.iozsa.sistemaferias.dto;

public record DashboardResponse(
        long funcionariosAtivos,
        long feriasAgendadas,
        long feriasEmAndamento,
        long feriasProximos30Dias
) {}
