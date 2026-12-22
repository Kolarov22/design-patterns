package com.campushub.patterns.behavioral.strategy.strategies;

import com.campushub.patterns.behavioral.strategy.PricingStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class StandardPricingStrategy implements PricingStrategy {
    @Override
    public String code() {
        return "STANDARD";
    }

    @Override
    public int priority() {
        return 4;
    }

    @Override
    public boolean appliesTo(Context context) {
        return true;
    }

    @Override
    public BigDecimal price(BigDecimal publishedBase) {
        return publishedBase;
    }
}
