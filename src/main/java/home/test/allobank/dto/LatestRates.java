package home.test.allobank.dto;

import java.util.Map;

public record LatestRates(
        String base,
        String date,
        Map<String, Double> rates
){}
