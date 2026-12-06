import java.sql.*;

public class TrainDAO {

    // 1. Пойыз қосу
    public void addTrain(String number, String name) {
        String sql = "INSERT INTO trains (train_number, train_name) VALUES (?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setString(2, name);
            ps.executeUpdate();

            System.out.println("Пойыз сәтті қосылды!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 2. Барлық пойыздарды көрсету
    public void showTrains() {
        String sql = "SELECT * FROM trains";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("train_number") + " | " +
                                rs.getString("train_name")
                );
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 3. Пойызды іздеу
    public void searchTrain(int id) {
        String sql = "SELECT * FROM trains WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Нөмірі: " + rs.getString("train_number"));
                    System.out.println("Атауы: " + rs.getString("train_name"));
                } else {
                    System.out.println("Пойыз табылмады!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 4. Пойыз мәліметін өзгерту
    public void updateTrain(int id, String number, String name) {
        String sql = "UPDATE trains SET train_number = ?, train_name = ? WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setString(2, name);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Пойыз өзгертілді!" : "Пойыз табылмады!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }

    // 5. Пойызды жою
    public void deleteTrain(int id) {
        String sql = "DELETE FROM trains WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Пойыз жойылды!" : "Пойыз табылмады!");

        } catch (SQLException e) {
            System.out.println("Қате: " + e.getMessage());
        }
    }
}
