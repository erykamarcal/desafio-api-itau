package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.TransactionRequest;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void addTransaction(TransactionRequest request){
            Transaction newTransaction = new Transaction(request.valor(), request.dataHora());
            transactionRepository.save(newTransaction);
    }

    public void clearTransactions() {
        transactionRepository.clear();
    }
}
