public class TicketPriceCalculator {

    private TicketPriceStrategy strategy;

    public void setStrategy(TicketPriceStrategy strategy) {
        this.strategy = strategy;
    }

    public double calculate(double basePrice) {

        if (strategy == null) {
            throw new IllegalStateException(
                    "Билет түрі таңдалмаған!"
            );
        }

        return strategy.calculatePrice(basePrice);
    }
}