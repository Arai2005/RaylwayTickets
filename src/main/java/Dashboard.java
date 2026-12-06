import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {

    private DAO dao;
    private Controller controller;

    private JTable table;
    private DefaultTableModel model;

    public Dashboard() {

        dao = new DAO();

        setTitle("TEMIRJOL BILETTERI");
        setSize(1050, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());
        getContentPane().setBackground(AppStyle.BACKGROUND);

        model = new DefaultTableModel(
                new String[]{
                        "ID",
                        "Аты-жөні",
                        "Телефон",
                        "Паспорт"
                },
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        controller = new Controller(dao, model);

        // SIDEBAR
        JPanel sidebar = createSidebar();
        add(sidebar, BorderLayout.WEST);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        AppStyle.stylePanel(mainPanel);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel("TEMIRJOL BILETTERI");

        AppStyle.styleTitle(title);

        mainPanel.add(title, BorderLayout.NORTH);

        // TABLE
        table = new JTable(model);

        AppStyle.styleTable(table);

        JScrollPane scrollPane = new JScrollPane(table);

        AppStyle.styleScrollPane(scrollPane);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        buttonPanel.setBackground(AppStyle.BACKGROUND);

        JButton addButton = new JButton("Add");
        JButton editButton = new JButton("Edit");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        AppStyle.styleButton(addButton);
        AppStyle.styleButton(editButton);
        AppStyle.styleSecondaryButton(deleteButton);
        AppStyle.styleSecondaryButton(refreshButton);

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);

        // BUTTON ACTIONS
        addButton.addActionListener(e -> addPassenger());

        editButton.addActionListener(e -> editPassenger());

        deleteButton.addActionListener(e -> deletePassenger());

        refreshButton.addActionListener(e -> controller.load());

        // LOAD PASSENGERS
        controller.load();
    }

    // SIDEBAR
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();

        AppStyle.styleSidebar(sidebar);

        sidebar.setPreferredSize(new Dimension(210, 0));

        sidebar.setLayout(
                new BoxLayout(sidebar, BoxLayout.Y_AXIS)
        );

        sidebar.setBorder(
                BorderFactory.createEmptyBorder(25, 15, 20, 15)
        );

        JLabel logo = new JLabel("RAILWAY");

        logo.setFont(new Font("Arial", Font.BOLD, 23));
        logo.setForeground(AppStyle.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        sidebar.add(logo);

        sidebar.add(Box.createVerticalStrut(40));

        JButton passengerButton = new JButton("Passengers");
        JButton componentsButton = new JButton("ComponentsPanel");
        JButton ticketButton = new JButton("Ticket Calculator");

        styleMenuButton(passengerButton);
        styleMenuButton(componentsButton);
        styleMenuButton(ticketButton);

        passengerButton.addActionListener(e -> controller.load());

        componentsButton.addActionListener(
                e -> openComponentsPanel()
        );

        ticketButton.addActionListener(
                e -> openTicketCalculator()
        );

        sidebar.add(passengerButton);

        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(componentsButton);

        sidebar.add(Box.createVerticalStrut(15));

        sidebar.add(ticketButton);

        return sidebar;
    }

    // MENU BUTTON STYLE
    private void styleMenuButton(JButton button) {

        button.setMaximumSize(new Dimension(180, 45));

        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setBackground(AppStyle.YELLOW);

        button.setForeground(AppStyle.TEXT);

        button.setFont(AppStyle.BOLD_FONT);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // ADD PASSENGER
    private void addPassenger() {

        JTextField nameField = new JTextField(15);
        JTextField phoneField = new JTextField(15);
        JTextField passportField = new JTextField(15);

        AppStyle.styleTextField(nameField);
        AppStyle.styleTextField(phoneField);
        AppStyle.styleTextField(passportField);

        Object[] fields = {
                "Аты-жөні:", nameField,
                "Телефон:", phoneField,
                "Паспорт:", passportField
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Жаңа жолаушы қосу",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            controller.add(
                    nameField.getText().trim(),
                    phoneField.getText().trim(),
                    passportField.getText().trim()
            );
        }
    }

    // EDIT PASSENGER
    private void editPassenger() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Алдымен жолаушыны таңдаңыз!"
            );

            return;
        }

        int id = Integer.parseInt(
                model.getValueAt(selectedRow, 0).toString()
        );

        String oldName =
                model.getValueAt(selectedRow, 1).toString();

        String oldPhone =
                model.getValueAt(selectedRow, 2).toString();

        JTextField nameField = new JTextField(oldName);
        JTextField phoneField = new JTextField(oldPhone);

        Object[] fields = {
                "Аты-жөні:", nameField,
                "Телефон:", phoneField
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Жолаушы мәліметін өзгерту",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            controller.edit(
                    id,
                    nameField.getText().trim(),
                    phoneField.getText().trim()
            );
        }
    }

    // DELETE PASSENGER
    private void deletePassenger() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Алдымен жолаушыны таңдаңыз!"
            );

            return;
        }

        int id = Integer.parseInt(
                model.getValueAt(selectedRow, 0).toString()
        );

        int result = JOptionPane.showConfirmDialog(
                this,
                "Осы жолаушыны жойғыңыз келе ме?",
                "Жолаушыны жою",
                JOptionPane.YES_NO_OPTION
        );

        if (result == JOptionPane.YES_OPTION) {
            controller.delete(id);
        }
    }

    // TICKET PRICE CALCULATOR
    private void openTicketCalculator() {

        TicketPriceCalculator calculator =
                new TicketPriceCalculator();

        JComboBox<String> ticketBox = new JComboBox<>(
                new String[]{
                        "Standard",
                        "Student",
                        "VIP"
                }
        );

        JTextField priceField = new JTextField("10000");

        JButton calculateButton =
                new JButton("Бағаны есептеу");

        JLabel resultLabel =
                new JLabel("Билет бағасы: ");

        JPanel panel = new JPanel(
                new GridLayout(3, 2, 10, 10)
        );

        panel.add(new JLabel("Билет түрі:"));
        panel.add(ticketBox);

        panel.add(new JLabel("Бастапқы баға:"));
        panel.add(priceField);

        panel.add(calculateButton);
        panel.add(resultLabel);

        calculateButton.addActionListener(e -> {

            try {

                double basePrice = Double.parseDouble(
                        priceField.getText().trim()
                );

                if (basePrice <= 0) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Баға нөлден үлкен болуы керек!"
                    );
                    return;
                }

                String selected =
                        ticketBox.getSelectedItem().toString();

                if (selected.equals("Standard")) {

                    calculator.setStrategy(
                            new StandardTicketStrategy()
                    );

                } else if (selected.equals("Student")) {

                    calculator.setStrategy(
                            new StudentTicketStrategy()
                    );

                } else {

                    calculator.setStrategy(
                            new VipTicketStrategy()
                    );
                }

                double finalPrice =
                        calculator.calculate(basePrice);

                resultLabel.setText(
                        String.format("Баға: %.2f ₸", finalPrice)
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Бағаны дұрыс енгізіңіз!"
                );
            }
        });

        JOptionPane.showMessageDialog(
                this,
                panel,
                "Ticket Price Calculator",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // COMPONENTS PANEL
    private void openComponentsPanel() {

        JDialog dialog = new JDialog(
                this,
                "Swing Components",
                true
        );

        dialog.setContentPane(new ComponentsPanel());

        dialog.setSize(750, 600);

        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Dashboard dashboard = new Dashboard();

            dashboard.setVisible(true);

        });
    }
}