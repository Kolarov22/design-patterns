package com.campushub.patterns.behavioral.strategy.strategies;

import com.campushub.patterns.behavioral.strategy.PricingStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class EarlyBirdPricingStrategy implements PricingStrategy {
    @Override
    public String code() {
        return "EARLY_BIRD";
    }

    @Override
    public int priority() {
        return 2;
    }

    @Override
    public boolean appliesTo(Context context) {
        return context.bookedOn().isBefore(context.eventDay().minusDays(13));
    }

    @Override
    public BigDecimal price(BigDecimal publishedBase) {
        return publishedBase.multiply(BigDecimal.valueOf(0.85)).setScale(2, RoundingMode.HALF_UP);
    }
}
