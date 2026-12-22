package com.campushub.patterns.behavioral.strategy.strategies;

import com.campushub.domain.ParticipantCategory;
import com.campushub.patterns.behavioral.strategy.PricingStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class StaffPricingStrategy implements PricingStrategy {
    @Override
    public String code() {
        return "STAFF";
    }

    @Override
    public int priority() {
        return 3;
    }

    @Override
    public boolean appliesTo(Context context) {
        return context.category() == ParticipantCategory.STAFF;
    }

    @Override
    public BigDecimal price(BigDecimal publishedBase) {
        return publishedBase.multiply(BigDecimal.valueOf(0.9)).setScale(2, RoundingMode.HALF_UP);
    }
}
