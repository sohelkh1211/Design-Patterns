package com.sohel.design.patterns.strategy;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class DepositService {
    // When Spring sees: Map<String, DepositStrategy> depositStrategyMap;
    // It interprets it as: Give me ALL beans that implement DepositStrategy
    private final Map<String, DepositStrategy> depositStrategyMap;

    public void process(Request request) {
        DepositStrategy depositStrategy = depositStrategyMap.get(request.getDepositType());
        depositStrategy.processDepositRequest(request);
    }
}
