import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class AppStyle {

    public static final Color BACKGROUND = new Color(255, 250, 225);
    public static final Color LIGHT_YELLOW = new Color(255, 243, 180);
    public static final Color YELLOW = new Color(245, 200, 70);
    public static final Color DARK_YELLOW = new Color(180, 135, 25);
    public static final Color WHITE = Color.WHITE;
    public static final Color TEXT = new Color(75, 65, 40);
    public static final Color BORDER = new Color(235, 215, 145);

    public static final Font FONT =
            new Font("Arial", Font.PLAIN, 14);

    public static final Font BOLD_FONT =
            new Font("Arial", Font.BOLD, 14);

    public static final Font TITLE_FONT =
            new Font("Arial", Font.BOLD, 23);

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BACKGROUND);
    }

    public static void styleButton(JButton button) {
        button.setBackground(YELLOW);
        button.setForeground(TEXT);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(150, 38));
    }

    public static void styleSecondaryButton(JButton button) {
        button.setBackground(LIGHT_YELLOW);
        button.setForeground(DARK_YELLOW);
        button.setFont(BOLD_FONT);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(BORDER));
    }

    public static void styleCard(JPanel panel) {
        panel.setBackground(WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER, 1),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
    }

    public static void styleLabel(JLabel label) {
        label.setFont(FONT);
        label.setForeground(TEXT);
    }

    public static void styleTitle(JLabel label) {
        label.setFont(TITLE_FONT);
        label.setForeground(DARK_YELLOW);
    }

    public static void styleTextField(JTextField field) {
        field.setFont(FONT);
        field.setBackground(WHITE);
        field.setForeground(TEXT);
        field.setCaretColor(DARK_YELLOW);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        ));
    }

    public static void styleComboBox(JComboBox<?> combo) {
        combo.setFont(FONT);
        combo.setBackground(WHITE);
        combo.setForeground(TEXT);
    }

    public static void styleCheckBox(JCheckBox checkBox) {
        checkBox.setFont(FONT);
        checkBox.setBackground(WHITE);
        checkBox.setForeground(TEXT);
    }

    public static void styleRadioButton(JRadioButton radio) {
        radio.setFont(FONT);
        radio.setBackground(WHITE);
        radio.setForeground(DARK_YELLOW);
    }

    public static void styleSpinner(JSpinner spinner) {
        spinner.setFont(FONT);
        spinner.setBackground(WHITE);
        spinner.setBorder(BorderFactory.createLineBorder(BORDER));
    }

    public static void styleTextArea(JTextArea area) {
        area.setFont(FONT);
        area.setBackground(WHITE);
        area.setForeground(TEXT);
        area.setCaretColor(DARK_YELLOW);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    public static void styleProgressBar(JProgressBar bar) {
        bar.setForeground(YELLOW);
        bar.setBackground(LIGHT_YELLOW);
        bar.setStringPainted(true);
        bar.setFont(BOLD_FONT);
    }

    public static void styleTable(JTable table) {
        table.setFont(FONT);
        table.setRowHeight(32);
        table.setBackground(WHITE);
        table.setForeground(TEXT);
        table.setGridColor(BORDER);
        table.setSelectionBackground(LIGHT_YELLOW);
        table.setSelectionForeground(TEXT);
        table.setShowVerticalLines(false);

        JTableHeader header = table.getTableHeader();
        header.setBackground(YELLOW);
        header.setForeground(TEXT);
        header.setFont(BOLD_FONT);
        header.setPreferredSize(new Dimension(0, 38));
    }

    public static void styleTabbedPane(JTabbedPane tabs) {
        tabs.setFont(BOLD_FONT);
        tabs.setBackground(BACKGROUND);
        tabs.setForeground(DARK_YELLOW);
    }

    public static void styleScrollPane(JScrollPane scroll) {
        scroll.setBorder(BorderFactory.createLineBorder(BORDER));
        scroll.getViewport().setBackground(WHITE);
    }

    public static void styleSidebar(JPanel sidebar) {
        sidebar.setBackground(DARK_YELLOW);
    }
}