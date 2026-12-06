public class StandardTicketStrategy implements TicketPriceStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice;
    }
}