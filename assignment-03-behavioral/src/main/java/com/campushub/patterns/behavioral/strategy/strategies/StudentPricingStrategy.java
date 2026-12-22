package com.campushub.patterns.behavioral.strategy.strategies;

import com.campushub.domain.ParticipantCategory;
import com.campushub.patterns.behavioral.strategy.PricingStrategy;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class StudentPricingStrategy implements PricingStrategy {
    @Override
    public String code() {
        return "STUDENT";
    }

    @Override
    public int priority() {
        return 1;
    }

    @Override
    public boolean appliesTo(Context context) {
        return context.category() == ParticipantCategory.STUDENT;
    }

    @Override
    public BigDecimal price(BigDecimal publishedBase) {
        return publishedBase.multiply(BigDecimal.valueOf(0.80)).setScale(2, RoundingMode.HALF_UP);
    }
}
