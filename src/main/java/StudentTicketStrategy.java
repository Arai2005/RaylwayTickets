public class StudentTicketStrategy implements TicketPriceStrategy {

    @Override
    public double calculatePrice(double basePrice) {
        return basePrice * 0.8;
    }
}
