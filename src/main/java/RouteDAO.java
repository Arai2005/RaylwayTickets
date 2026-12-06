import java.sql.*;

public class RouteDAO {

    // 1. Бағыт қосу
    public void addRoute(String departure, String arrival,
                         String departureTime, String arrivalTime) {

        String sql = "INSERT INTO routes (departure_city, arrival_city, departure_time, arrival_time) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, departure);
            ps.setString(2, arrival);
            ps.setTimestamp(3, Timestamp.valueOf(departureTime));
            ps.setTimestamp(4, Timestamp.valueOf(arrivalTime));

            ps.executeUpdate();

            System.out.println("Бағыт сәтті қосылды!");

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 2. Барлық бағыттарды көрсету
    public void showRoutes() {
        String sql = "SELECT * FROM routes";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("departure_city") + " | " +
                                rs.getString("arrival_city") + " | " +
                                rs.getTimestamp("departure_time") + " | " +
                                rs.getTimestamp("arrival_time")
                );
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 3. Бағытты іздеу
    public void searchRoute(int id) {
        String sql = "SELECT * FROM routes WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Қайдан: " + rs.getString("departure_city"));
                    System.out.println("Қайда: " + rs.getString("arrival_city"));
                    System.out.println("Жөнелту: " + rs.getTimestamp("departure_time"));
                    System.out.println("Келу: " + rs.getTimestamp("arrival_time"));
                } else {
                    System.out.println("Бағыт табылмады!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 4. Бағытты өзгерту
    public void updateRoute(int id, String departure, String arrival,
                            String departureTime, String arrivalTime) {

        String sql = "UPDATE routes SET departure_city = ?, arrival_city = ?, departure_time = ?, arrival_time = ? WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, departure);
            ps.setString(2, arrival);
            ps.setTimestamp(3, Timestamp.valueOf(departureTime));
            ps.setTimestamp(4, Timestamp.valueOf(arrivalTime));
            ps.setInt(5, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Бағыт өзгертілді!" : "Бағыт табылмады!");

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 5. Бағытты жою
    public void deleteRoute(int id) {
        String sql = "DELETE FROM routes WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Бағыт жойылды!" : "Бағыт табылмады!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }
}
