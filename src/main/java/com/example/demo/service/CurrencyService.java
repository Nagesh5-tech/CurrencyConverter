package com.example.demo.service;

import com.example.demo.dto.CurrencyResponse;

public interface CurrencyService {
    CurrencyResponse convert(String from, String to, Double amount);
}

