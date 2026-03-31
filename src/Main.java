import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        InMemoryStore store = new InMemoryStore();
        PricingService pricingService = new PricingService();
        pricingService.addRule(new WeekendPricingRule(1.2));

        AdminService adminService = new AdminService(store, pricingService);
        SearchService searchService = new SearchService(store);
        BookingService bookingService = new BookingService(store, new PaymentService());

        Movie movie = adminService.addMovie("MrBean", "English", 155);
        Theater theater = adminService.addTheater("INOX", "Bangalore");

        Screen screen = adminService.addScreen(theater, "Screen 1", ScreenType.IMAX, seats());
        Show show = createShow(movie.getId(), theater.getId(), screen.getId());
        adminService.addShow(show);
        adminService.seedShowSeats(show, screen, 180.0, 250.0);

        System.out.println("Movies in Bangalore: " + searchService.listMoviesByCity("Bangalore").size());
        System.out.println("Shows for MrBean: " + searchService.listShowsByMovie(movie.getId()).size());

        Booking booking = bookingService.bookTickets("user1", show.getId(), sampleSeatIds(),
            PaymentMethod.UPI);
        System.out.println("Booking status: " + booking.getStatus());
    }

    private static List<Seat> seats() {
        List<Seat> seats = new ArrayList<>();
        seats.add(new Seat("A1", "A", 1, SeatType.GOLD));
        seats.add(new Seat("A2", "A", 2, SeatType.GOLD));
        seats.add(new Seat("B1", "B", 1, SeatType.PLATINUM));
        seats.add(new Seat("B2", "B", 2, SeatType.PLATINUM));
        return seats;
    }

    private static Show createShow(String movieId, String theaterId, String screenId) {
        String showId = IdGenerator.generateId("SH-");
        LocalDateTime start = LocalDateTime.now().plusDays(1).withHour(18).withMinute(0);
        LocalDateTime end = start.plusHours(3);
        return new Show(showId, movieId, theaterId, screenId, start, end);
    }

    private static List<String> sampleSeatIds() {
        return Arrays.asList("A1", "A2");
    }
}
