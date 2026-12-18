package br.com.itau.desafio_itau.model;

import java.time.OffsetDateTime;

public record Transaction(double valor, OffsetDateTime dataHora) {}
