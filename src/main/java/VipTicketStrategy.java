public class VipTicketStrategy implements TicketPriceStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * 1.5;
    }
}
