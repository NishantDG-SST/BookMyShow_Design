import java.util.ArrayList;
import java.util.List;

public class BookingService {
    private final InMemoryStore store;
    private final PaymentService paymentService;

    public BookingService(InMemoryStore store, PaymentService paymentService) {
        this.store = store;
        this.paymentService = paymentService;
    }

    public Booking bookTickets(String userId, String showId, List<String> seatIds, PaymentMethod method) {
        List<ShowSeat> selectedSeats = new ArrayList<>();
        List<ShowSeat> showSeats = store.getShowSeats(showId);
        if (showSeats.isEmpty()) {
            throw new BookingException("Show not found or seats not configured");
        }

        synchronized (showSeats) {
            for (ShowSeat showSeat : showSeats) {
                if (seatIds.contains(showSeat.getSeat().getId())) {
                    if (showSeat.getAvailability() != SeatAvailability.AVAILABLE) {
                        throw new BookingException("Seat unavailable: " + showSeat.getSeat().getId());
                    }
                    showSeat.setAvailability(SeatAvailability.HELD);
                    selectedSeats.add(showSeat);
                }
            }

            if (selectedSeats.size() != seatIds.size()) {
                for (ShowSeat showSeat : selectedSeats) {
                    showSeat.setAvailability(SeatAvailability.AVAILABLE);
                }
                throw new BookingException("One or more seats are invalid");
            }
        }

        String bookingId = IdGenerator.generateId("BK-");
        Booking booking = new Booking(bookingId, userId, showId, seatIds);
        store.bookings().put(bookingId, booking);

        double amount = 0.0;
        for (ShowSeat showSeat : selectedSeats) {
            amount += showSeat.getCurrentPrice();
        }

        PaymentResult payment = paymentService.processPayment(bookingId, amount, method);
        if (payment.isSuccess()) {
            booking.setStatus(BookingStatus.CONFIRMED);
            for (ShowSeat showSeat : selectedSeats) {
                showSeat.setAvailability(SeatAvailability.BOOKED);
            }
            return booking;
        }

        synchronized (showSeats) {
            for (ShowSeat showSeat : selectedSeats) {
                showSeat.setAvailability(SeatAvailability.AVAILABLE);
            }
        }
        booking.setStatus(BookingStatus.FAILED);
        return booking;
    }

    public void cancelBooking(String bookingId) {
        Booking booking = store.bookings().get(bookingId);
        if (booking == null || booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new BookingException("Booking not found or not cancellable");
        }

        List<ShowSeat> showSeats = store.getShowSeats(booking.getShowId());
        synchronized (showSeats) {
            for (ShowSeat showSeat : showSeats) {
                if (booking.getSeatIds().contains(showSeat.getSeat().getId())) {
                    showSeat.setAvailability(SeatAvailability.AVAILABLE);
                }
            }
        }
        booking.setStatus(BookingStatus.CANCELLED);
    }
}
