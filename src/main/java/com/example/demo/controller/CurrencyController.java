package com.example.demo.controller;

import com.example.demo.dto.CurrencyResponse;
import com.example.demo.service.CurrencyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CurrencyController {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping("/")
    public String home() {
        return "currency";
    }

    @GetMapping("/convert")
    public String convert(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam Double amount,
            Model model) {

        CurrencyResponse response =
                currencyService.convert(from, to, amount);

        // 🔑 VERY IMPORTANT
        model.addAttribute("result", response.getResult());

        return "currency";
    }
}
