import java.sql.*;

public class TicketDAO {

    // 1. Билет қосу
    public void addTicket(int passengerId, int trainId,
                          int routeId, int wagonId,
                          int seatNumber, double price,
                          String status) {

        String sql = "INSERT INTO tickets " +
                "(passenger_id, train_id, route_id, wagon_id, seat_number, price, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, passengerId);
            ps.setInt(2, trainId);
            ps.setInt(3, routeId);
            ps.setInt(4, wagonId);
            ps.setInt(5, seatNumber);
            ps.setDouble(6, price);
            ps.setString(7, status);

            ps.executeUpdate();
            System.out.println("Билет сәтті қосылды!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 2. Барлық билеттерді көрсету
    public void showTickets() {
        String sql = "SELECT * FROM tickets ORDER BY id";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getInt("passenger_id") + " | " +
                                rs.getInt("train_id") + " | " +
                                rs.getInt("route_id") + " | " +
                                rs.getInt("wagon_id") + " | " +
                                rs.getInt("seat_number") + " | " +
                                rs.getDouble("price") + " | " +
                                rs.getString("status")
                );
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 3. Билет іздеу
    public void searchTicket(int id) {
        String sql = "SELECT * FROM tickets WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Жолаушы: " + rs.getInt("passenger_id"));
                    System.out.println("Пойыз: " + rs.getInt("train_id"));
                    System.out.println("Бағыт: " + rs.getInt("route_id"));
                    System.out.println("Вагон: " + rs.getInt("wagon_id"));
                    System.out.println("Орын: " + rs.getInt("seat_number"));
                    System.out.println("Бағасы: " + rs.getDouble("price"));
                    System.out.println("Статусы: " + rs.getString("status"));
                } else {
                    System.out.println("Билет табылмады!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 4. Билет мәліметтерін өзгерту
    public void updateTicket(int id, double price, String status) {
        String sql = "UPDATE tickets SET price = ?, status = ? WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setString(2, status);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                    "Билет өзгертілді!" : "Билет табылмады!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 5. Билетті жою
    public void deleteTicket(int id) {
        String sql = "DELETE FROM tickets WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                    "Билет жойылды!" : "Билет табылмады!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }
}