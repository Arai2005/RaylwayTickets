import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PassengerDAO {

    // 1. Жолаушы қосу
    public boolean addPassenger(String name, String phone, String passport) {
        String sql = "INSERT INTO passengers " +
                "(full_name, phone, passport_number) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, passport);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            showError(e);
            return false;
        }
    }

    // 2. Барлық жолаушыларды шығару
    public void showPassengers() {
        String sql = "SELECT * FROM passengers";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("full_name") + " | " +
                                rs.getString("phone") + " | " +
                                rs.getString("passport_number")
                );
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    // 3. ID бойынша жолаушы іздеу
    public void searchPassenger(int id) {
        String sql = "SELECT * FROM passengers WHERE id = ?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("ID: " + rs.getInt("id"));
                    System.out.println("Аты: " + rs.getString("full_name"));
                    System.out.println("Телефон: " + rs.getString("phone"));
                    System.out.println("Паспорт: " + rs.getString("passport_number"));
                } else {
                    System.out.println("Жолаушы табылмады!");
                }
            }

        } catch (SQLException e) {
            showError(e);
        }
    }

    // 4. Жолаушы мәліметтерін өзгерту
    public boolean updatePassenger(int id, String name, String phone) {
        String sql = "UPDATE passengers SET full_name=?, phone=? WHERE id=?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            showError(e);
            return false;
        }
    }

    // 5. Жолаушыны өшіру
    public boolean deletePassenger(int id) {
        String sql = "DELETE FROM passengers WHERE id=?";

        try (Connection conn = DBConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            showError(e);
            return false;
        }
    }

    // 6. Жолаушыларды кестеге шығару
    public DefaultTableModel getPassengersTable() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"ID", "Аты-жөні", "Телефон", "Паспорт"}, 0
        );

        String sql = "SELECT * FROM passengers ORDER BY id";

        try (Connection conn = DBConnection.getInstance().getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("phone"),
                        rs.getString("passport_number")
                });
            }

        } catch (SQLException e) {
            showError(e);
        }

        return model;
    }

    // 7. Қателерді көрсету
    private void showError(SQLException e) {
        JOptionPane.showMessageDialog(
                null,
                "Қате: " + e.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}