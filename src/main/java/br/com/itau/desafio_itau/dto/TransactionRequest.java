package br.com.itau.desafio_itau.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.OffsetDateTime;

public record TransactionRequest(

        @Schema(description = "Valor da transação. Deve ser maior ou igual a zero.",
                example = "123.45")
        @NotNull(message = "O valor é obrigatório.")
        @PositiveOrZero(message = "O valor não pode ser negativo.")
        Double valor,

        @Schema(description = "Data e hora da transação, em ISO 8601 e Não pode estar no futuro.")
        @NotNull(message = "A data é obrigatória")
        @PastOrPresent(message = "A data não pode ser no futuro.")
        OffsetDateTime dataHora) {
}
