public interface PricingRule {
    boolean applies(Show show);
    double multiplier();
    String name();
}
