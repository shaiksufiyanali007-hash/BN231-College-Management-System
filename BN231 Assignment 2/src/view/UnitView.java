package view;

import controller.UnitController;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.DataManager;
import model.Unit;

public class UnitView extends JFrame {

    private final JTextField codeField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField creditsField = new JTextField();
    private final JTextField descriptionField = new JTextField();
    private final JTextField prerequisitesField = new JTextField();
    private final JTextArea outputArea = new JTextArea();
    private final UnitController controller = new UnitController();

    public UnitView() {
        setTitle("Unit Management");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
        form.add(new JLabel("Unit Code:"));
        form.add(codeField);
        form.add(new JLabel("Unit Name:"));
        form.add(nameField);
        form.add(new JLabel("Credits:"));
        form.add(creditsField);
        form.add(new JLabel("Description:"));
        form.add(descriptionField);
        form.add(new JLabel("Prerequisites:"));
        form.add(prerequisitesField);

        JButton addBtn = new JButton("Add Unit");
        JButton viewBtn = new JButton("View Units");
        JButton searchBtn = new JButton("Search by Code");
        JButton sortBtn = new JButton("Sort by Name");
        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(viewBtn);
        buttons.add(searchBtn);
        buttons.add(sortBtn);

        form.add(addBtn);
        form.add(viewBtn);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addUnit());
        viewBtn.addActionListener(e -> refreshOutput());
        searchBtn.addActionListener(e -> searchUnit());
        sortBtn.addActionListener(e -> {
            controller.sortUnitsByName();
            refreshOutput();
        });

        refreshOutput();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addUnit() {
        int credits = parseInt(creditsField.getText(), 0);
        Unit unit = new Unit(codeField.getText(), nameField.getText(), credits, descriptionField.getText(), prerequisitesField.getText());
        boolean success = controller.addUnit(unit);
        JOptionPane.showMessageDialog(this, success ? "Unit added successfully." : "Invalid or duplicate unit.");
        refreshOutput();
    }

    private void searchUnit() {
        Unit unit = controller.searchUnitByCode(codeField.getText());
        if (unit == null) {
            outputArea.setText("Unit not found.");
        } else {
            outputArea.setText(formatUnit(unit));
        }
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder("Units\n-----\n");
        for (Unit u : DataManager.units) {
            sb.append(formatUnit(u)).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private String formatUnit(Unit u) {
        return u.getCode() + " - " + u.getName() + " | Credits: " + u.getCredits() +
                " | Prerequisites: " + u.getPrerequisites() + " | Description: " + u.getDescription();
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
