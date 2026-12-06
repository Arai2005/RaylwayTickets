public class TicketUpdateTask implements Runnable {

    @Override
    public void run() {
        System.out.println("Билет ақпараттары жаңартылуда...");

        try {
            Thread.sleep(3000);

            System.out.println("Билет ақпараттары сәтті жаңартылды!");

        } catch (InterruptedException e) {
            System.out.println("Жаңарту тоқтатылды.");
            Thread.currentThread().interrupt();
        }
    }
}
