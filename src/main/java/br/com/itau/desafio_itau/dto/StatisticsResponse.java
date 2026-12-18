package br.com.itau.desafio_itau.dto;

public record StatisticsResponse(
        long count,
        double sum,
        double avg,
        double min,
        double max
) {}
