package view;

import controller.InstructorController;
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
import model.Instructor;

public class InstructorView extends JFrame {

    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextArea outputArea = new JTextArea();
    private final InstructorController controller = new InstructorController();

    public InstructorView() {
        setTitle("Instructor Management");
        setSize(550, 340);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Instructor ID:"));
        form.add(idField);
        form.add(new JLabel("Instructor Name:"));
        form.add(nameField);

        JButton addBtn = new JButton("Add Instructor");
        JButton viewBtn = new JButton("View Instructors");
        JButton searchBtn = new JButton("Search by ID");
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

        addBtn.addActionListener(e -> addInstructor());
        viewBtn.addActionListener(e -> refreshOutput());
        searchBtn.addActionListener(e -> searchInstructor());
        sortBtn.addActionListener(e -> {
            controller.sortInstructorsByName();
            refreshOutput();
        });

        refreshOutput();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addInstructor() {
        boolean success = controller.addInstructor(new Instructor(idField.getText(), nameField.getText()));
        JOptionPane.showMessageDialog(this, success ? "Instructor added successfully." : "Invalid or duplicate instructor.");
        refreshOutput();
    }

    private void searchInstructor() {
        Instructor instructor = controller.searchInstructorById(idField.getText());
        outputArea.setText(instructor == null ? "Instructor not found." : instructor.toString());
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder("Instructors\n-----------\n");
        for (Instructor i : DataManager.instructors) {
            sb.append(i).append("\n");
        }
        outputArea.setText(sb.toString());
    }
}
