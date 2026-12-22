package com.campushub.patterns.behavioral.chain;

import com.campushub.domain.EventStatus;
import com.campushub.exception.CampusException;
import com.campushub.service.ReservationContext;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Order(1)
public class EventSchedulingCheck implements ReservationCheck {
    @Override
    public void check(ReservationContext context) {
        var startDate = context.event().getStartsAt();
        var status = context.event().getStatus();

        if (startDate.isBefore(LocalDateTime.now()) || !EventStatus.SCHEDULED.equals(status)) {
            throw CampusException.rule(HttpStatus.CONFLICT, "EVENT_CLOSED", "eventId", "Event should be scheduled and start in the future (UTC)");
        }
    }
}
