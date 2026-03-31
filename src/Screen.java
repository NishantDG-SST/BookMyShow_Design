import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Screen {
    private final String id;
    private final String name;
    private final ScreenType screenType;
    private final List<Seat> seats = new ArrayList<>();

    public Screen(String id, String name, ScreenType screenType) {
        this.id = id;
        this.name = name;
        this.screenType = screenType;
    }

    public void addSeat(Seat seat) {
        seats.add(seat);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ScreenType getScreenType() {
        return screenType;
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }
}
