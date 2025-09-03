package com.ollama.test.wallet;

import com.ollama.test.wallet.api.DailyStockData;
import com.ollama.test.wallet.api.StockData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

import java.util.function.Function;

@Slf4j
public class StockService implements Function<StockRequest, StockResponse> {

    private RestTemplate restTemplate;

    @Value("${api.key.twelvedata}")
    private String twelveDataApiKey;

    public StockService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public StockResponse apply(StockRequest stockRequest) {
        StockData data = restTemplate.getForObject("https://api.twelvedata.com/time_series?symbol={0}&interval=1min&outputsize=1&apikey={1}",
                StockData.class,
                stockRequest.company(),
                twelveDataApiKey);
        DailyStockData latestData = data.getValues().get(0);
        log.info("Get stock prices: {} -> {}", stockRequest.company(), latestData.getClose());
        return new StockResponse(Float.parseFloat(latestData.getClose()));

    }
}
