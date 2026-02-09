package home.test.allobank;

import home.test.allobank.config.FinanceMemoryConfig;
import home.test.allobank.dto.ExchangeRatesResponse;
import home.test.allobank.services.strategy.HistoricalServiceImpl;
import home.test.allobank.services.strategy.LatestRatesServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@SpringBootTest
class AllobankApplicationTests {

	@Autowired
	private FinanceMemoryConfig memoryStorage;

	@Test
	void testGetLatestIdrRates() {
		ExchangeRatesResponse result = (ExchangeRatesResponse) memoryStorage.getData("latest_idr_rates");

		assertTrue(result.isStatus());
		assertEquals("000", result.getStatusCode());

		assertNotNull(result.getData());
		Map<?, ?> innerData = (Map<?, ?>) result.getData();
		assertTrue(innerData.containsKey("USD_BuySpread_IDR"));
	}

	@Test
	void testGetHistoricalIdrRates() {
		ExchangeRatesResponse result = (ExchangeRatesResponse) memoryStorage.getData("historical_idr_usd");

		assertTrue(result.isStatus());
		assertEquals("000", result.getStatusCode());
		assertNotNull(result.getData());

		Map<?, ?> innerData = (Map<?, ?>) result.getData();
		assertTrue(innerData.containsKey("rates"), "Historical Data must be have field 'rates'");
	}

	@Test
	void testGetCurrencyRates() {
		ExchangeRatesResponse result = (ExchangeRatesResponse) memoryStorage.getData("supported_currencies");

		assertTrue(result.isStatus());
		assertEquals("000", result.getStatusCode());

		assertNotNull(result.getData());
		Map<?, ?> innerData = (Map<?, ?>) result.getData();
		assertTrue(innerData.containsKey("USD"), "Currencies Data must be 'USD'");
	}

	@Test
	void verifyDataInitialization() {
		Object latestData = memoryStorage.getData("latest_idr_rates");
		Object historyData = memoryStorage.getData("historical_idr_usd");
		Object currencyData = memoryStorage.getData("supported_currencies");

		assertNotNull(latestData);
		assertNotNull(historyData);
		assertNotNull(currencyData);

		if (latestData instanceof ExchangeRatesResponse) {
			assertTrue(((ExchangeRatesResponse) latestData).isStatus());
		}
	}
}