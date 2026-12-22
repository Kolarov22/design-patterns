package com.campushub.patterns.behavioral.strategy;

import com.campushub.domain.Event;
import com.campushub.domain.Participant;
import com.campushub.exception.CampusException;
import com.campushub.service.ReservationContext;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Component
public class PricingStrategySelector {
    private final List<PricingStrategy> strategies;
    private final Clock clock;

    public PricingStrategySelector(List<PricingStrategy> strategies, Clock clock) {
        this.strategies = List.copyOf(strategies);
        this.clock = clock;
    }

    public BaseQuote price(Event event, Participant participant) {
        // Optional naming idea (not a requirement): "ParticipantRatePolicy".
        // Optional naming idea (not a requirement): "AdvanceTicketStrategy".
        // Optional naming idea (not a requirement): "CampusDiscountChoice".
        // Optional naming idea (not a requirement): "choosePublishedRate".
        // Optional naming idea (not a requirement): "registeredRatePolicies".
        // Optional naming idea (not a requirement): "usesOnlyOneApplicableCampusRate".
        // Earlier design notes used "exclusive rate selection".
        // Earlier design notes used "PolicyPrecedenceNotes.java".
        // TODO [A3-ST-01] Register four strategy implementations and select one for this quote.
        // Determine the early window using UTC dates and resolve overlap with the documented precedence.
        // Criteria: no stacking, one rounded BigDecimal base, add-ons left to A2 decorators.
        // Reflection: how could a new policy be added without editing the facade?
        var category = participant.getCategory();
        var bookedOn = LocalDate.ofInstant(clock.instant(), clock.getZone());
        var eventDay = LocalDate.of(event.getStartsAt().toLocalDate().getYear(),
                                    event.getStartsAt().toLocalDate().getMonth(),
                                    event.getStartsAt().toLocalDate().getDayOfMonth()
                                    );

        var context = new PricingStrategy.Context(category, bookedOn, eventDay);

        return strategies.stream().sorted(Comparator.comparingInt(PricingStrategy::priority))
                .filter(strategy -> strategy.appliesTo(context))
                .findFirst()
                .map(strategy -> new BaseQuote(strategy.code(), strategy.price(event.getBasePrice())))
                .orElseThrow(() -> CampusException.incomplete("A3-ST-01"));

        // throw CampusException.incomplete("A3-ST-01");
    }

    public record BaseQuote(String policy, BigDecimal amount) {}
}
