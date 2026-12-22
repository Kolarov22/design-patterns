package com.campushub.patterns.behavioral.chain;

import com.campushub.domain.AddOn;
import com.campushub.domain.EventFormat;
import com.campushub.exception.CampusException;
import com.campushub.service.ReservationContext;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@Order(5)
public class AddOnsCheck implements ReservationCheck {
    @Override
    public void check(ReservationContext context) {
        var event = context.event();
        var addOns = context.addons();

        boolean cateringAtOnlineEvent = addOns.stream().anyMatch(addOn -> AddOn.CATERING.equals(addOn)) && EventFormat.ONLINE.equals(event.getFormat());

        if (cateringAtOnlineEvent) {
            throw CampusException.rule(HttpStatus.UNPROCESSABLE_ENTITY, "CATERING_ONSITE_ONLY", "addons", "Catering is not allowed for an online event.");
        }
    }
}
