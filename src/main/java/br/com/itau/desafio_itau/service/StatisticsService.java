package br.com.itau.desafio_itau.service;

import br.com.itau.desafio_itau.dto.StatisticsResponse;
import br.com.itau.desafio_itau.model.Transaction;
import br.com.itau.desafio_itau.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.DoubleSummaryStatistics;
import java.util.List;

@Service
public class StatisticsService {

    private final TransactionRepository transactionRepository;

    public StatisticsService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public StatisticsResponse getStatistics(){
        OffsetDateTime limit = OffsetDateTime.now().minusSeconds(60);
        List<Transaction> window = transactionRepository.findByDataHoraAfter(limit);

        if (window.isEmpty()){
            return new StatisticsResponse(0,0,0,0,0);
        }

        DoubleSummaryStatistics stats = new DoubleSummaryStatistics();
        for (Transaction t : window) {
            stats.accept(t.valor());
        }

        return new StatisticsResponse(
                stats.getCount(),
                stats.getSum(),
                stats.getAverage(),
                stats.getMin(),
                stats.getMax()
        );
    }
}
