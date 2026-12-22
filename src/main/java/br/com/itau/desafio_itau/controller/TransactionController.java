package br.com.itau.desafio_itau.controller;

import br.com.itau.desafio_itau.dto.TransactionRequest;
import br.com.itau.desafio_itau.service.TransactionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Transações", description = "Registro e remoção de transações")
@RestController
@RequestMapping("/transacao")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }


    @Operation(summary = "Registra uma transação")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Transação aceita"),
            @ApiResponse(responseCode = "400", description = "JSON inválido ou ilegível"),
            @ApiResponse(responseCode = "422", description = "Campo ausente, valor negativo ou data no futuro")
    })
    @PostMapping
    public ResponseEntity<Void> register(@RequestBody @Valid TransactionRequest request) {
        transactionService.addTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Operation(summary = "Apaga todas as transações")
    @ApiResponse(responseCode = "200", description = "Transações apagadas")
    @DeleteMapping
    public ResponseEntity<Void> clear() {
        transactionService.clearTransactions();
        return ResponseEntity.ok().build();
    }
}
