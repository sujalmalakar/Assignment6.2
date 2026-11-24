package model;

import java.util.LinkedHashMap;
import java.util.Map;

public class CurrencyConverter {

    private final Map<String, Double> currencies = new LinkedHashMap<>();

    public CurrencyConverter() {
        currencies.put("USD - US Dollar", 1.0);
        currencies.put("EUR - Euro", 0.92);
        currencies.put("GBP - British Pound", 0.79);
        currencies.put("TRY - Turkish Lira", 34.5);
        currencies.put("JPY - Japanese Yen", 150.0);
    }

    public Map<String, Double> getCurrencies() {
        return currencies;
    }

    public double convert(double amount, String from, String to) {
        double amountInUSD = amount / currencies.get(from);
        return amountInUSD * currencies.get(to);
    }
}
