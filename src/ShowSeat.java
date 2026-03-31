public class ShowSeat {
    private final String showId;
    private final Seat seat;
    private final double basePrice;
    private double currentPrice;
    private SeatAvailability availability;

    public ShowSeat(String showId, Seat seat, double basePrice) {
        this.showId = showId;
        this.seat = seat;
        this.basePrice = basePrice;
        this.currentPrice = basePrice;
        this.availability = SeatAvailability.AVAILABLE;
    }

    public String getShowId() {
        return showId;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double currentPrice) {
        this.currentPrice = currentPrice;
    }

    public SeatAvailability getAvailability() {
        return availability;
    }

    public void setAvailability(SeatAvailability availability) {
        this.availability = availability;
    }
}
