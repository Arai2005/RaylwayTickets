import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Controller {

    private DAO dao;
    private DefaultTableModel model;

    public Controller(DAO dao, DefaultTableModel model) {
        this.dao = dao;
        this.model = model;
    }

    // 1. Кестені жаңарту
    public void load() {
        model.setRowCount(0);

        DefaultTableModel dbModel = dao.getPassengersTable();

        for (int i = 0; i < dbModel.getRowCount(); i++) {
            model.addRow(new Object[]{
                    dbModel.getValueAt(i, 0),
                    dbModel.getValueAt(i, 1),
                    dbModel.getValueAt(i, 2),
                    dbModel.getValueAt(i, 3)
            });
        }
    }

    // 2. Жолаушы қосу
    public void add(String name, String phone, String passport) {

        if (name.trim().isEmpty()
                || phone.trim().isEmpty()
                || passport.trim().isEmpty()) {

            JOptionPane.showMessageDialog(null,
                    "Барлық өрістерді толтырыңыз!");
            return;
        }

        boolean result = dao.addPassenger(name, phone, passport);

        if (result) {
            load();
            JOptionPane.showMessageDialog(null,
                    "Жолаушы сәтті қосылды!");
        }
    }

    // 3. Жолаушыны өзгерту
    public void edit(int id, String name, String phone) {

        if (name.trim().isEmpty() || phone.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Өрістерді толтырыңыз!");
            return;
        }

        boolean result = dao.updatePassenger(id, name, phone);

        if (result) {
            load();
            JOptionPane.showMessageDialog(null,
                    "Мәлімет сәтті өзгертілді!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Өзгерту орындалмады!");
        }
    }

    // 4. Жолаушыны жою
    public void delete(int id) {

        boolean result = dao.deletePassenger(id);

        if (result) {
            load();
            JOptionPane.showMessageDialog(null,
                    "Жолаушы жойылды!");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Жою орындалмады!");
        }
    }
}