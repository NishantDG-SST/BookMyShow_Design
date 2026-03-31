import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SearchService {
    private final InMemoryStore store;

    public SearchService(InMemoryStore store) {
        this.store = store;
    }

    public List<Movie> listMoviesByCity(String city) {
        List<Movie> result = new ArrayList<>();
        for (Map.Entry<String, Show> entry : store.shows().entrySet()) {
            Show show = entry.getValue();
            Theater theater = store.theaters().get(show.getTheaterId());
            if (theater != null && theater.getCity().equalsIgnoreCase(city)) {
                Movie movie = store.movies().get(show.getMovieId());
                if (movie != null && !result.contains(movie)) {
                    result.add(movie);
                }
            }
        }
        return result;
    }

    public List<Theater> listTheatersByCity(String city) {
        List<Theater> result = new ArrayList<>();
        for (Theater theater : store.theaters().values()) {
            if (theater.getCity().equalsIgnoreCase(city)) {
                result.add(theater);
            }
        }
        return result;
    }

    public List<Show> listShowsByMovie(String movieId) {
        List<Show> result = new ArrayList<>();
        for (Show show : store.shows().values()) {
            if (show.getMovieId().equals(movieId)) {
                result.add(show);
            }
        }
        return result;
    }

    public List<ShowSeat> listSeatsByShow(String showId) {
        return new ArrayList<>(store.getShowSeats(showId));
    }
}
