import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryStore {
    private final Map<String, Movie> movies = new HashMap<>();
    private final Map<String, Theater> theaters = new HashMap<>();
    private final Map<String, Show> shows = new HashMap<>();
    private final Map<String, List<ShowSeat>> showSeats = new HashMap<>();
    private final Map<String, Booking> bookings = new HashMap<>();

    public Map<String, Movie> movies() {
        return movies;
    }

    public Map<String, Theater> theaters() {
        return theaters;
    }

    public Map<String, Show> shows() {
        return shows;
    }

    public Map<String, Booking> bookings() {
        return bookings;
    }

    public List<ShowSeat> getShowSeats(String showId) {
        if (!shows.containsKey(showId)) {
            throw new IllegalStateException("Show not found: " + showId);
        }
        List<ShowSeat> seats = showSeats.get(showId);
        if (seats == null || seats.isEmpty()) {
            throw new IllegalStateException("Show has no seats: " + showId);
        }
        return seats;
    }

    public void addShowSeat(String showId, ShowSeat seat) {
        showSeats.computeIfAbsent(showId, ignored -> new ArrayList<>()).add(seat);
    }

    public void removeShowSeats(String showId) {
        showSeats.remove(showId);
    }
}
