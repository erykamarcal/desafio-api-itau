package br.com.itau.desafio_itau.controller;

import br.com.itau.desafio_itau.dto.TransactionRequest;
import br.com.itau.desafio_itau.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transacao")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<Void> register(@RequestBody @Valid TransactionRequest request) {
        transactionService.addTransaction(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
