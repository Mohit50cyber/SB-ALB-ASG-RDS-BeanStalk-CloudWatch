package com.mysql.service;

import com.mysql.model.ExchangeRate;
import com.mysql.repo.ExchangeRateRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExchangeRateService {

    @Autowired
    private ExchangeRateRepo exchangeRateRepo;

    public ExchangeRate addExchangeRate(ExchangeRate exchangeRate){
        return exchangeRateRepo.save(exchangeRate);
    }

    public double getAmount(String sourceCurrency , String targetCurrency){
        ExchangeRate exchangeRate= exchangeRateRepo.findBySourceCurrencyAndTargetCurrency(sourceCurrency,targetCurrency);
        return exchangeRate == null ? 0 : exchangeRate.getAmount();
    }
}
