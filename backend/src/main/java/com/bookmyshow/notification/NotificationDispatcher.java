package com.bookmyshow.notification;

import com.bookmyshow.entity.Booking;
import com.bookmyshow.entity.ShowSeat;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationDispatcher {

    private final List<Notifier> notifiers;

    public NotificationDispatcher(List<Notifier> notifiers) {
        this.notifiers = notifiers;
    }

    @Async
    public void sendBookingConfirmation(Booking booking, List<ShowSeat> seats, String email, String phoneNumber) {
        for (Notifier notifier : notifiers) {
            if (notifier instanceof EmailNotifier && email != null && !email.isEmpty()) {
                ((EmailNotifier) notifier).sendBookingConfirmation(booking, seats, email);
            } else if (notifier instanceof SmsNotifier && phoneNumber != null && !phoneNumber.isEmpty()) {
                ((SmsNotifier) notifier).sendBookingConfirmation(booking, seats, phoneNumber);
            } else {
                notifier.sendBookingConfirmation(booking, seats);
            }
        }
    }
}
