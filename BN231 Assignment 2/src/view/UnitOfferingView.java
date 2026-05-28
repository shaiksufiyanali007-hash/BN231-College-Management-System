package view;

import controller.UnitOfferingController;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import model.DataManager;
import model.Instructor;
import model.Term;
import model.Unit;
import model.UnitOffering;

public class UnitOfferingView extends JFrame {

    private final JTextField offeringIdField = new JTextField();
    private final JTextField capacityField = new JTextField("30");
    private final JComboBox<Unit> unitBox = new JComboBox<>();
    private final JComboBox<Instructor> instructorBox = new JComboBox<>();
    private final JComboBox<Term> termBox = new JComboBox<>();
    private final JTextArea outputArea = new JTextArea();
    private final UnitOfferingController controller = new UnitOfferingController();

    public UnitOfferingView() {
        setTitle("Unit Offering Management");
        setSize(680, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        loadComboBoxes();

        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
        form.add(new JLabel("Offering ID:"));
        form.add(offeringIdField);
        form.add(new JLabel("Unit:"));
        form.add(unitBox);
        form.add(new JLabel("Instructor:"));
        form.add(instructorBox);
        form.add(new JLabel("Term:"));
        form.add(termBox);
        form.add(new JLabel("Capacity:"));
        form.add(capacityField);

        JButton addBtn = new JButton("Add Offering");
        JButton viewBtn = new JButton("View Offerings");
        JButton searchBtn = new JButton("Search Offering");
        JButton sortBtn = new JButton("Sort by Unit Code");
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

        addBtn.addActionListener(e -> addOffering());
        viewBtn.addActionListener(e -> refreshOutput());
        searchBtn.addActionListener(e -> searchOffering());
        sortBtn.addActionListener(e -> {
            controller.sortOfferingsByUnitCode();
            refreshOutput();
        });

        refreshOutput();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadComboBoxes() {
        for (Unit unit : DataManager.units) unitBox.addItem(unit);
        for (Instructor instructor : DataManager.instructors) instructorBox.addItem(instructor);
        for (Term term : DataManager.terms) termBox.addItem(term);
    }

    private void addOffering() {
        Unit unit = (Unit) unitBox.getSelectedItem();
        Instructor instructor = (Instructor) instructorBox.getSelectedItem();
        Term term = (Term) termBox.getSelectedItem();
        if (unit == null || instructor == null || term == null) {
            JOptionPane.showMessageDialog(this, "Please add at least one unit, instructor and term first.");
            return;
        }
        UnitOffering offering = new UnitOffering(offeringIdField.getText(), unit, instructor, term, parseInt(capacityField.getText(), 30));
        boolean success = controller.addUnitOffering(offering);
        JOptionPane.showMessageDialog(this, success ? "Unit offering added successfully." : "Invalid or duplicate offering.");
        refreshOutput();
    }

    private void searchOffering() {
        UnitOffering offering = controller.searchOfferingById(offeringIdField.getText());
        outputArea.setText(offering == null ? "Offering not found." : formatOffering(offering));
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder("Unit Offerings\n--------------\n");
        for (UnitOffering offering : DataManager.unitOfferings) {
            sb.append(formatOffering(offering)).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private String formatOffering(UnitOffering o) {
        return o.getOfferingId() + " | " + o.getUnit().getCode() + " - " + o.getUnit().getName() +
                " | Instructor: " + o.getInstructor().getName() + " | Term: " +
                o.getTerm().getTermName() + " " + o.getTerm().getYear() + " | Capacity: " + o.getCapacity();
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
