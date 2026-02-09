package home.test.allobank.services.strategy;

import home.test.allobank.services.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@Slf4j
@RequiredArgsConstructor
public class HistoricalServiceImpl implements IDRDataFetcher {

    private final RestTemplate restTemplate;

    @Value("${resourceType.historical}")
    private String resourceType;

    @Value("${external.api.historical-path}")
    private String historicalPath;

    @Override
    public String getResourceType() {
        return resourceType;
    }

    @Override
    public Object fetchData() {
        return restTemplate.getForObject(historicalPath, Object.class);
    }
}
