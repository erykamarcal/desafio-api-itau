package br.com.itau.desafio_itau.controller;

import br.com.itau.desafio_itau.dto.StatisticsResponse;
import br.com.itau.desafio_itau.service.StatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Estatísticas", description = "Estatísticas dos últimos 60 segundos")
@RestController
@RequestMapping("/estatistica")
public class StatisticsController {

    private final StatisticsService statisticsService;

    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @Operation(summary = "Calcula as estatísticas dos últimos 60 segundos")
    @ApiResponse(responseCode = "200", description = "Estatísticas (tudo zero se não houver transações)")
    @GetMapping
    public ResponseEntity<StatisticsResponse> getStatistics() {
        StatisticsResponse response = statisticsService.getStatistics();
        return ResponseEntity.ok(response);
    }
}