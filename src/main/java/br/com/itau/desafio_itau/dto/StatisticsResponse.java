package br.com.itau.desafio_itau.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record StatisticsResponse(
        @Schema(description = "Quantidade de transações nos últimos 60 segundos", example = "10")
        long count,

        @Schema(description = "Soma dos valores", example = "1234.56")
        double sum,

        @Schema(description = "Média dos valores", example = "123.456")
        double avg,

        @Schema(description = "Menor valor", example = "12.34")
        double min,

        @Schema(description = "Maior valor", example = "123.56")
        double max
) {}
