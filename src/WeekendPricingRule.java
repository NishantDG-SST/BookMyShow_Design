import java.time.DayOfWeek;

public class WeekendPricingRule implements PricingRule {
    private final double multiplier;

    public WeekendPricingRule(double multiplier) {
        this.multiplier = multiplier;
    }

    @Override
    public boolean applies(Show show) {
        DayOfWeek day = show.getStartTime().getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    @Override
    public double multiplier() {
        return multiplier;
    }

    @Override
    public String name() {
        return "Weekend";
    }
}
