package home.test.allobank.dto;

import java.util.Map;

public record Currencies(
        Map<String, String> currency
) {}
