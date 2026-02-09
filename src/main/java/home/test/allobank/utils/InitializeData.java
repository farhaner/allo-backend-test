package home.test.allobank.utils;

import home.test.allobank.config.FinanceMemoryConfig;
import home.test.allobank.services.IDRDataFetcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class InitializeData implements ApplicationRunner {

    private final List<IDRDataFetcher> strategies;
    private final FinanceMemoryConfig memoryStorage;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.info("[Startup] Starting automatic data capture via Strategy...");

        for (IDRDataFetcher strategy : strategies) {
            try {
                Object data = strategy.fetchData();
                memoryStorage.save(strategy.getResourceType(), data);
                log.info("Successfully loaded resource: {}", strategy.getResourceType());
            } catch (Exception e) {
                log.error("Failed to load resource: {} | Error: {}",
                        strategy.getResourceType(), e.getMessage());
            }
        }
        memoryStorage.lockStorage();
        log.info("[Startup] All resource is Loaded and Storage is Locked (Immutable)");
    }
}
