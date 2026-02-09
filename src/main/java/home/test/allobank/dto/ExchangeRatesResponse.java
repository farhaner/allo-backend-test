package home.test.allobank.dto;

import lombok.Data;

@Data
public class ExchangeRatesResponse {
    private boolean status;
    private String statusCode;
    private String message;
    private Object data;
}
