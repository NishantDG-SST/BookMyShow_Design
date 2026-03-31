import java.util.ArrayList;
import java.util.List;

public class AdminService {
    private final InMemoryStore store;
    private final PricingService pricingService;

    public AdminService(InMemoryStore store, PricingService pricingService) {
        this.store = store;
        this.pricingService = pricingService;
    }

    public Movie addMovie(String title, String language, int durationMinutes) {
        String id = IdGenerator.generateId("MOV-");
        Movie movie = new Movie(id, title, language, durationMinutes);
        store.movies().put(id, movie);
        return movie;
    }

    public void deleteMovie(String movieId) {
        store.movies().remove(movieId);
    }

    public Theater addTheater(String name, String city) {
        String id = IdGenerator.generateId("TH-");
        Theater theater = new Theater(id, name, city);
        store.theaters().put(id, theater);
        return theater;
    }

    public void deleteTheater(String theaterId) {
        store.theaters().remove(theaterId);
    }

    public Screen addScreen(Theater theater, String name, ScreenType screenType, List<Seat> seats) {
        String id = IdGenerator.generateId("SCR-");
        Screen screen = new Screen(id, name, screenType);
        for (Seat seat : seats) {
            screen.addSeat(seat);
        }
        theater.addScreen(screen);
        return screen;
    }

    public Show addShow(Show show) {
        store.shows().put(show.getId(), show);
        return show;
    }

    public void deleteShow(String showId) {
        store.shows().remove(showId);
        store.removeShowSeats(showId);
    }

    public void seedShowSeats(Show show, Screen screen, double goldPrice, double platinumPrice) {
        for (Seat seat : screen.getSeats()) {
            double basePrice = seat.getType() == SeatType.PLATINUM ? platinumPrice : goldPrice;
            store.addShowSeat(show.getId(), new ShowSeat(show.getId(), seat, basePrice));
        }
        refreshShowPricing(show.getId());
    }

    public void updateShowPricingRules(List<PricingRule> rules) {
        for (PricingRule rule : rules) {
            pricingService.addRule(rule);
        }
    }

    public void refreshShowPricing(String showId) {
        Show show = store.shows().get(showId);
        if (show == null) {
            return;
        }
        for (ShowSeat showSeat : store.getShowSeats(showId)) {
            showSeat.setCurrentPrice(pricingService.calculatePrice(show, showSeat));
        }
    }

    public List<ShowSeat> getSeatsWithPricing(String showId) {
        refreshShowPricing(showId);
        return new ArrayList<>(store.getShowSeats(showId));
    }
}
