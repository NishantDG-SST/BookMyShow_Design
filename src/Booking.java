import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Booking {
    private final String id;
    private final String userId;
    private final String showId;
    private final List<String> seatIds;
    private final LocalDateTime createdAt;
    private BookingStatus status;

    public Booking(String id, String userId, String showId, List<String> seatIds) {
        this.id = id;
        this.userId = userId;
        this.showId = showId;
        this.seatIds = new ArrayList<>(seatIds);
        this.createdAt = LocalDateTime.now();
        this.status = BookingStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    public String getShowId() {
        return showId;
    }

    public List<String> getSeatIds() {
        return Collections.unmodifiableList(seatIds);
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}
