package br.com.itau.desafio_itau.repository;

import br.com.itau.desafio_itau.model.Transaction;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Repository
public class TransactionRepository {

    private final Queue<Transaction> transactions = new ConcurrentLinkedQueue<>();

    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    public void clear() {
        transactions.clear();
    }

    public List<Transaction> findByDataHoraAfter(OffsetDateTime limit) {
        List<Transaction> result = new ArrayList<>();
        for (Transaction transaction : transactions) {
            if (transaction.dataHora().isAfter(limit)) {
                result.add(transaction);
            }
        }
        return result;
    }
}
