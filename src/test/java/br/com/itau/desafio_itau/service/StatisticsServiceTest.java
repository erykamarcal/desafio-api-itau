package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.StatisticsResponse;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StatisticsServiceTest {

    private TransactionRepository repository;
    private StatisticsService service;

    @BeforeEach
    void preparar() {
        repository = new TransactionRepository();
        service = new StatisticsService(repository,60);// janeala padrao do enunciado;
    }

    @Test
    void deveRetornarZerosQuandoNaoHaTransacoes() {
        StatisticsResponse stats = service.getStatistics();

        assertEquals(0, stats.count());
        assertEquals(0.0, stats.sum());
        assertEquals(0.0, stats.avg());
        assertEquals(0.0, stats.min());
        assertEquals(0.0, stats.max());
    }

    @Test
    void deveRespeitarJanelaConfiguravel() {
        StatisticsService janelaDeDezSegundos = new StatisticsService(repository, 10);
        repository.save(new Transaction(10.0, OffsetDateTime.now().minusSeconds(30)));
        assertEquals(0, janelaDeDezSegundos.getStatistics().count());
        assertEquals(1, service.getStatistics().count());
    }

    @Test
    void deveCalcularEstatisticasDasTransacoesDentroDaJanela() {

        OffsetDateTime recente = OffsetDateTime.now().minusSeconds(10);
        repository.save(new Transaction(10.0, recente));
        repository.save(new Transaction(20.0, recente));
        repository.save(new Transaction(60.0, recente));

        StatisticsResponse stats = service.getStatistics();

        assertEquals(3, stats.count());
        assertEquals(90.0, stats.sum(), 0.001);
        assertEquals(30.0, stats.avg(), 0.001);
        assertEquals(10.0, stats.min(), 0.001);
        assertEquals(60.0, stats.max(), 0.001);
    }

    @Test
    void deveIgnorarTransacoesComMaisDeSessentaSegundos() {
        repository.save(new Transaction(10.0, OffsetDateTime.now().minusSeconds(10)));
        repository.save(new Transaction(999.0, OffsetDateTime.now().minusSeconds(61)));

        StatisticsResponse stats = service.getStatistics();

        assertEquals(1, stats.count());
        assertEquals(10.0, stats.sum(), 0.001);
    }

    @Test
    void deveRetornarZerosQuandoTodasAsTransacoesSaoAntigas() {
        repository.save(new Transaction(50.0, OffsetDateTime.now().minusSeconds(300)));
        StatisticsResponse stats = service.getStatistics();
        assertEquals(0, stats.count());
        assertEquals(0.0, stats.min());
        assertEquals(0.0, stats.max());
    }

    @Test
    void deveTratarUmaUnicaTransacao() {
        repository.save(new Transaction(42.0, OffsetDateTime.now().minusSeconds(5)));

        StatisticsResponse stats = service.getStatistics();

        assertEquals(1, stats.count());
        assertEquals(42.0, stats.sum(), 0.001);
        assertEquals(42.0, stats.avg(), 0.001);
        assertEquals(42.0, stats.min(), 0.001);
        assertEquals(42.0, stats.max(), 0.001);
    }
}