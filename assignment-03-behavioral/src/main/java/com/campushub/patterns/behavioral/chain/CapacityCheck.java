package com.campushub.patterns.behavioral.chain;

import com.campushub.exception.CampusException;
import com.campushub.repository.BookingRepository;
import com.campushub.service.ReservationContext;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
@Order(4)
@RequiredArgsConstructor
public class CapacityCheck implements ReservationCheck {
    private final BookingRepository bookingRepository;

    @Override
    public void check(ReservationContext context) {
        var capacity = context.event().getCapacity();
        var bookings = bookingRepository.countByEventId(context.event().getId());

        if (capacity == bookings ) {
            throw CampusException.rule(HttpStatus.CONFLICT, "EVENT_FULL", "eventId", "Event is full");
        }
    }
}
