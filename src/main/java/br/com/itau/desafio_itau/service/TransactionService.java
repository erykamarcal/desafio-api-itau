package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.TransactionRequest;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);


    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void addTransaction(TransactionRequest request) {
        Transaction newTransaction = new Transaction(request.valor(), request.dataHora());
        transactionRepository.save(newTransaction);
        log.debug("Transação registrada com dataHora {}", request.dataHora());

    }

    public void clearTransactions() {
        transactionRepository.clear();
        log.info("Todas as transações foram apagadas");
    }
}
