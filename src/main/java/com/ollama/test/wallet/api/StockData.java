package com.ollama.test.wallet.api;

import lombok.Getter;

import java.util.List;

@Getter
public class StockData {
    private List<DailyStockData> values;
}
