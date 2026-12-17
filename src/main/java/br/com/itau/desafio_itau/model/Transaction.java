package br.com.itau.desafio_itau.model;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record Transaction(BigDecimal valor, OffsetDateTime dataHora) {}
