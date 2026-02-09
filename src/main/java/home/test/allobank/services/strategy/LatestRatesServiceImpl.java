package home.test.allobank.services.strategy;

import home.test.allobank.services.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
@Slf4j
@RequiredArgsConstructor
public class LatestRatesServiceImpl implements IDRDataFetcher {

    private final RestTemplate restTemplate;

    @Value("${resourceType.latestRates}")
    private String resourceType;

    @Value("${external.api.latestRates-path}")
    private String latestRatesPath;

    @Value("${internal.config.github-username}")
    private String usernameGithub;

    @Override
    public String getResourceType() {
        return resourceType;
    }

    @Override
    public Object fetchData() {
        Map<String, Object> response = restTemplate.getForObject(latestRatesPath, Map.class);
        double spreadFactor = calculateSpreadFactor(usernameGithub);

        Map<String, Double> rates = (Map<String, Double>) response.get("rates");
        double rateUsd = rates.get("USD");
        double buySpreadIdr = (1 / rateUsd) * (1 + spreadFactor);
        response.put("USD_BuySpread_IDR", buySpreadIdr);

        return response;
    }

    private double calculateSpreadFactor(String username) {
        int sum = username.toLowerCase().chars().sum();
        return (sum % 1000) / 100000.0;
    }
}
