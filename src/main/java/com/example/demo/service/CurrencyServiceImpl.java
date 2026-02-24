package com.example.demo.service;

import com.example.demo.dto.CurrencyResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class CurrencyServiceImpl implements CurrencyService {

    @Value("${exchangerate.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    @Override
    public CurrencyResponse convert(String from, String to, Double amount) {

        String url = "https://api.exchangerate.host/convert"
                + "?access_key=" + apiKey
                + "&from=" + from
                + "&to=" + to
                + "&amount=" + amount;

        return restTemplate.getForObject(url, CurrencyResponse.class);
    }
}
