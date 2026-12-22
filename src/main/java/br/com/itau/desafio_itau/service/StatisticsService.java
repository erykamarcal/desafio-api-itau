package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.StatisticsResponse;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class StatisticsService {

    private final TransactionRepository transactionRepository;
    private static final Logger log = LoggerFactory.getLogger(StatisticsService.class);


    public StatisticsService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public StatisticsResponse getStatistics(){
        long inicio = System.nanoTime();

        OffsetDateTime limit = OffsetDateTime.now().minusSeconds(60);
        List<Transaction> window = transactionRepository.findByDataHoraAfter(limit);
        log.debug("{} transações na janela de 60 segundos", window.size());


        if (window.isEmpty()){
            log.debug("Estatisticas calculadas em {} ns (0 transacoes)", System.nanoTime() - inicio);
            return new StatisticsResponse(0,0,0,0,0);
        }

        DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
        for (Transaction t : window) {
            stats.accept(t.valor());
        }

        log.debug("Estatisticas calculadas em {} ns para {} transacoes",
                System.nanoTime() - inicio, window.size());

        return new StatisticsResponse(
                stats.getCount(),
                stats.getSum(),
                stats.getAverage(),
                stats.getMin(),
                stats.getMax()
        );
    }
}
