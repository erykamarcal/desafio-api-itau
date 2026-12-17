package br.com.itau.desafio_itau.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public record TransactionRequest (

    @NotNull(message = "O valor é obrigatório.")
    @PositiveOrZero(message = "O valor não pode ser negativo.")
    BigDecimal valor,

    @NotNull(message = "A data é obrigatória")
    @PastOrPresent(message = "A data não pode ser no futuro.")
    OffsetDateTime dataHora) {}
