import javax.swing.*;

public class Main {

    public static void main(String[] args) {

        // 1. Strategy паттернін тексеру
        TicketPriceCalculator calculator = new TicketPriceCalculator();

        calculator.setStrategy(new StandardTicketStrategy());
        System.out.println("Standard: " + calculator.calculate(10000));

        calculator.setStrategy(new StudentTicketStrategy());
        System.out.println("Student: " + calculator.calculate(10000));

        calculator.setStrategy(new VipTicketStrategy());
        System.out.println("VIP: " + calculator.calculate(10000));


        // 2. Multithreading - Runnable және Thread
        Thread updateThread = new Thread(new TicketUpdateTask());
        updateThread.start();


        // 3. GUI интерфейсін іске қосу
        SwingUtilities.invokeLater(() -> {

            new Dashboard().setVisible(true);

        });
    }
}