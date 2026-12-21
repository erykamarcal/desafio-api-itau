package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.TransactionRequest;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TransactionServiceTest {

    private TransactionRepository repository;
    private TransactionService service;

    @BeforeEach
    void preparar() {
        repository = new TransactionRepository();
        service = new TransactionService(repository);
    }

    private List<Transaction> buscarTudo() {
        return repository.findByDataHoraAfter(OffsetDateTime.now().minusHours(1));
    }

    @Test
    void deveSalvarTransacaoNoRepositorio() {
        OffsetDateTime dataHora = OffsetDateTime.now().minusSeconds(5);
        TransactionRequest requisicao = new TransactionRequest(100.50, dataHora);

        service.addTransaction(requisicao);

        List<Transaction> guardadas = buscarTudo();
        assertEquals(1, guardadas.size());
        assertEquals(100.50, guardadas.get(0).valor(), 0.001);
        assertEquals(dataHora, guardadas.get(0).dataHora());
    }

    @Test
    void deveSalvarVariasTransacoes() {
        OffsetDateTime dataHora = OffsetDateTime.now().minusSeconds(5);

        service.addTransaction(new TransactionRequest(10.0, dataHora));
        service.addTransaction(new TransactionRequest(20.0, dataHora));
        service.addTransaction(new TransactionRequest(30.0, dataHora));

        assertEquals(3, buscarTudo().size());
    }

    @Test
    void deveLimparTodasAsTransacoes() {
        OffsetDateTime dataHora = OffsetDateTime.now().minusSeconds(5);
        service.addTransaction(new TransactionRequest(10.0, dataHora));
        service.addTransaction(new TransactionRequest(20.0, dataHora));

        service.clearTransactions();

        assertTrue(buscarTudo().isEmpty());
    }

    @Test
    void deveLimparSemErroQuandoNaoHaTransacoes() {
        service.clearTransactions();

        assertTrue(buscarTudo().isEmpty());
    }
}