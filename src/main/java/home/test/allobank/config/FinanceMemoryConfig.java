package home.test.allobank.config;

import home.test.allobank.dto.ExchangeRatesResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
@Slf4j
public class FinanceMemoryConfig {

    private Map<String, Object> storage = new ConcurrentHashMap<>();
    private boolean isLocked = false;
    ExchangeRatesResponse response = new ExchangeRatesResponse();

    public void save(String resourceType, Object data) {
        storage.put(resourceType, data);
    }

    public void lockStorage() {
        storage = Collections.unmodifiableMap(storage);
        isLocked = true;
    }

    public ExchangeRatesResponse getData(String resourceType) {
        log.info("Get data for resource type: {}", resourceType);

        Object data = storage.get(resourceType);
        log.info("Data: {}", data);

        if (data == null) {

            response.setStatus(false);
            response.setStatusCode("904");
            response.setMessage("Resource not found");
            response.setData(null);

            return response;
        }
        response.setStatus(true);
        response.setStatusCode("000");
        response.setMessage("Success");
        response.setData(data);

        return response;
    }

    public boolean hasData(String resourceType) {
        return storage.containsKey(resourceType);
    }
}
