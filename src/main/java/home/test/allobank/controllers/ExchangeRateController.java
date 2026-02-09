package home.test.allobank.controllers;

import home.test.allobank.config.FinanceMemoryConfig;
import home.test.allobank.dto.ExchangeRatesResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/finance")
@RequiredArgsConstructor
public class ExchangeRateController {

    private final FinanceMemoryConfig memoryStorage;

    //  resourceType =  latest_idr_rates, historical_idr_usd, atau supported_currencies
    @GetMapping("/data/{resourceType}")
    public ResponseEntity<ExchangeRatesResponse> getFinanceData(@PathVariable String resourceType) {
        return ResponseEntity.ok(memoryStorage.getData(resourceType));
    }
}
