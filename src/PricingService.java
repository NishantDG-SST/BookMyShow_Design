import java.util.ArrayList;
import java.util.List;

public class PricingService {
    private final List<PricingRule> rules = new ArrayList<>();

    public void addRule(PricingRule rule) {
        rules.add(rule);
    }

    public double calculatePrice(Show show, ShowSeat showSeat) {
        double multiplier = 1.0;
        for (PricingRule rule : rules) {
            if (rule.applies(show)) {
                multiplier *= rule.multiplier();
            }
        }
        return showSeat.getBasePrice() * multiplier;
    }
}
