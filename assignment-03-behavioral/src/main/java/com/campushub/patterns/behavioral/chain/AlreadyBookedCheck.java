package com.campushub.patterns.behavioral.chain;

import com.campushub.exception.CampusException;
import com.campushub.repository.BookingRepository;
import com.campushub.service.ReservationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@Order(3)
@RequiredArgsConstructor
public class AlreadyBookedCheck implements ReservationCheck {
    private final BookingRepository bookingRepository;

    @Override
    public void check(ReservationContext context) {
        var eventId = context.event().getId();
        var participantId = context.participant().getId();
        var alreadyBooked = bookingRepository.existsByEventIdAndParticipantId(eventId, participantId);

        if (alreadyBooked){
            throw CampusException.rule(HttpStatus.CONFLICT, "ALREADY_BOOKED", "participantId", "You already booked this event.");
        }

    }
}
