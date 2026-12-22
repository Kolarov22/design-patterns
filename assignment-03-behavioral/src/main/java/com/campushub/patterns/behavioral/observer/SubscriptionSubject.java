package com.campushub.patterns.behavioral.observer;

import com.campushub.domain.Channel;
import com.campushub.domain.Event;
import com.campushub.domain.Participant;
import com.campushub.domain.Subscription;
import com.campushub.repository.SubscriptionRepository;
import com.campushub.service.NotificationService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class SubscriptionSubject implements EventSubject {
    private final SubscriptionRepository subscriptions;
    private final NotificationService delivery;

    public SubscriptionSubject(SubscriptionRepository subscriptions, NotificationService delivery) {
        this.subscriptions = subscriptions;
        this.delivery = delivery;
    }

    @Override
    public Subscription subscribe(Event event, Participant participant, Channel channel) {
        // Optional naming idea (not a requirement): "EditionUpdatePublisher".
        // Optional naming idea (not a requirement): "SubscriberDeliveryCallback".
        // Optional naming idea (not a requirement): "EventNoticeRegistration".
        // Optional naming idea (not a requirement): "broadcastEditionUpdate".
        // Earlier design notes used "removeEditionListener".
        // Optional naming idea (not a requirement): "editionObserverRoster".
        // Earlier design notes used "dropsCallbackAfterUnsubscribe".
        // Earlier design notes used "subscription delivery snapshot".
        // TODO [A3-OB-01] Register an observer for this event, participant, and channel once.
        var observer = subscriptions.findByEventIdAndParticipantIdAndChannel(event.getId(), participant.getId(), channel);

        if (observer.isPresent()) {
            return observer.get();
        }

        return subscriptions.save(new Subscription(event, participant, channel));

        // Registrations must survive the current HTTP request. Repeating the registration is harmless.
        // throw CampusException.incomplete("A3-OB-01");
    }

    @Override
    public void unsubscribe(Event event, Participant participant, Channel channel) {
        // TODO [A3-OB-01] Remove that registration. Other channels and events remain subscribed.
        Optional<Subscription> subscription = subscriptions.findByEventIdAndParticipantIdAndChannel(event.getId(), participant.getId(), channel);

        if (subscription.isEmpty()) {
            return;
        }

        subscriptions.delete(subscription.get());

        // throw CampusException.incomplete("A3-OB-01");
    }

    @Override
    public int publish(EventChange change) {
        // TODO [A3-OB-01] Fan out the change through explicit EventObserver callbacks.
        // Use the A2 notification service to reach the adapters. Criteria: send once per registered
        // channel, never for a different event or a removed subscriber. Who owns the subscriber list?
        var subscribedEvents = subscriptions.findByEventIdOrderByIdAsc(change.eventId());
        List<EventObserver> observers = subscribedEvents.stream()
                .map(this::toObserver)
                .toList();

        observers.forEach(observer -> {
            observer.onChange(change);
        });

        return observers.size();
        // throw CampusException.incomplete("A3-OB-01");
    }

    @Override
    public int observerCount(long eventId) {
        // TODO [A3-OB-01] Inspect live registrations for the Explorer without delivery.
        return subscriptions.findByEventIdOrderByIdAsc(eventId).size();
        // throw CampusException.incomplete("A3-OB-01");
    }

    private EventObserver toObserver(Subscription subscription) {
        return change -> delivery.send(
                subscription.getId(),
                subscription.getParticipant(),
                subscription.getChannel(),
                change.subject(),
                change.detail()
        );
    }
}
