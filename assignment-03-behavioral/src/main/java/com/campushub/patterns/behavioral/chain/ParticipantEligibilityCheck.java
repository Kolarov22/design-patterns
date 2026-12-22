package com.campushub.patterns.behavioral.chain;

import com.campushub.exception.CampusException;
import com.campushub.service.ReservationContext;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class ParticipantEligibilityCheck implements ReservationCheck {

    @Override
    public void check(ReservationContext context) {
        var isEligible = context.participant().isEligible();

        if (!isEligible) {
            throw CampusException.rule(HttpStatus.UNPROCESSABLE_ENTITY, "NOT_ELIGIBLE", "participantId", "Participant is not eligible");
        }
    }


}
