package controller;

import model.CurrencyConverter;
import java.util.Map;

public class CurrencyConverterController {

    private final CurrencyConverter converter;

    public CurrencyConverterController() {
        converter = new CurrencyConverter();
    }

    public Map<String, Double> getCurrencies() {
        return converter.getCurrencies();
    }

    public double convertCurrency(double amount, String from, String to) {
        return converter.convert(amount, from, to);
    }
}