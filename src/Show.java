import java.time.LocalDateTime;

public class Show {
    private final String id;
    private final String movieId;
    private final String theaterId;
    private final String screenId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;

    public Show(String id, String movieId, String theaterId, String screenId,
            LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.movieId = movieId;
        this.theaterId = theaterId;
        this.screenId = screenId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public String getId() {
        return id;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getTheaterId() {
        return theaterId;
    }

    public String getScreenId() {
        return screenId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}
