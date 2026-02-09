package home.test.allobank.dto;

import java.util.Map;

public record Historical(
        String base,
        String start_date,
        String end_date,
        Map<String, Map<String, Double>> rates
) {
}
