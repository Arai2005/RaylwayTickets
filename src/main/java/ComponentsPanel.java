import javax.swing.*;
import java.awt.*;

public class ComponentsPanel extends JPanel {

    private JComboBox<String> comboBox;
    private JCheckBox checkBox;

    private JRadioButton radio1;
    private JRadioButton radio2;

    private JSpinner spinner;
    private JTextArea textArea;
    private JProgressBar progressBar;

    public ComponentsPanel() {

        AppStyle.stylePanel(this);

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("COMPONENTS PANEL");

        AppStyle.styleTitle(title);

        add(title, BorderLayout.NORTH);

        JPanel main = new JPanel(new BorderLayout());

        AppStyle.styleCard(main);

        JTabbedPane tabs = new JTabbedPane();

        AppStyle.styleTabbedPane(tabs);

        // Бірінші қойынды
        JPanel panel = new JPanel(new GridLayout(5, 2, 12, 15));

        panel.setBackground(Color.WHITE);

        // JComboBox
        JLabel routeLabel = new JLabel("Бағыт:");

        comboBox = new JComboBox<>(new String[]{
                "Алматы - Астана",
                "Алматы - Шымкент",
                "Алматы - Түркістан",
                "Астана - Қарағанды"
        });

        AppStyle.styleComboBox(comboBox);

        // JCheckBox
        JLabel baggageLabel = new JLabel("Қосымша:");

        checkBox = new JCheckBox("Багаж қосу");

        AppStyle.styleCheckBox(checkBox);

        // JRadioButton
        JLabel typeLabel = new JLabel("Билет түрі:");

        radio1 = new JRadioButton("Эконом");
        radio2 = new JRadioButton("Бизнес");

        AppStyle.styleRadioButton(radio1);
        AppStyle.styleRadioButton(radio2);

        radio1.setSelected(true);

        ButtonGroup group = new ButtonGroup();

        group.add(radio1);
        group.add(radio2);

        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        radioPanel.setBackground(Color.WHITE);

        radioPanel.add(radio1);
        radioPanel.add(radio2);

        // JSpinner
        JLabel countLabel = new JLabel("Жолаушылар саны:");

        spinner = new JSpinner(
                new SpinnerNumberModel(1, 1, 10, 1)
        );

        AppStyle.styleSpinner(spinner);

        // JTextArea
        JLabel commentLabel = new JLabel("Ескертпе:");

        textArea = new JTextArea(4, 20);

        textArea.setText("Қосымша ақпарат енгізіңіз...");

        AppStyle.styleTextArea(textArea);

        JScrollPane textScroll = new JScrollPane(textArea);

        AppStyle.styleScrollPane(textScroll);

        panel.add(routeLabel);
        panel.add(comboBox);

        panel.add(baggageLabel);
        panel.add(checkBox);

        panel.add(typeLabel);
        panel.add(radioPanel);

        panel.add(countLabel);
        panel.add(spinner);

        panel.add(commentLabel);
        panel.add(textScroll);

        // Екінші қойынды
        JPanel progressPanel = new JPanel(new BorderLayout(15, 15));

        progressPanel.setBackground(Color.WHITE);

        progressPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 20, 30, 20)
        );

        JLabel progressLabel = new JLabel("Брондау барысы:");

        progressBar = new JProgressBar(0, 100);

        progressBar.setValue(70);

        progressBar.setString("70%");

        AppStyle.styleProgressBar(progressBar);

        progressPanel.add(progressLabel, BorderLayout.NORTH);

        progressPanel.add(progressBar, BorderLayout.CENTER);

        // Қойындылар
        tabs.addTab("Брондау", panel);

        tabs.addTab("Прогресс", progressPanel);

        main.add(tabs, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        // Submit батырмасы
        JButton submit = new JButton("Submit");

        AppStyle.styleButton(submit);

        submit.addActionListener(e -> showData());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        bottom.setBackground(AppStyle.BACKGROUND);

        bottom.add(submit);

        add(bottom, BorderLayout.SOUTH);
    }

    // Енгізілген ақпаратты көрсету
    private void showData() {

        String route = comboBox.getSelectedItem().toString();

        String baggage = checkBox.isSelected() ? "Иә" : "Жоқ";

        String ticketType = radio1.isSelected() ? "Эконом" : "Бизнес";

        int count = (int) spinner.getValue();

        String comment = textArea.getText();

        String result =
                "Бағыт: " + route +
                        "\nБагаж: " + baggage +
                        "\nБилет түрі: " + ticketType +
                        "\nЖолаушылар саны: " + count +
                        "\nЕскертпе: " + comment +
                        "\nПрогресс: " + progressBar.getValue() + "%";

        JOptionPane.showMessageDialog(
                this,
                result,
                "Таңдалған мәліметтер",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
