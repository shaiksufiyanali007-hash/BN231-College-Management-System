package view;

import controller.StudentController;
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
import model.Student;

public class StudentView extends JFrame {

    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextArea outputArea = new JTextArea();
    private final StudentController controller = new StudentController();

    public StudentView() {
        setTitle("Student Management");
        setSize(550, 360);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Student ID:"));
        form.add(idField);
        form.add(new JLabel("Student Name:"));
        form.add(nameField);

        JButton addBtn = new JButton("Add Student");
        JButton viewBtn = new JButton("View Students");
        JButton sortBtn = new JButton("Sort by Name");
        JButton searchBtn = new JButton("Search by ID");
        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(viewBtn);
        buttons.add(sortBtn);
        buttons.add(searchBtn);

        form.add(addBtn);
        form.add(viewBtn);
        add(form, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        addBtn.addActionListener(e -> addStudent());
        viewBtn.addActionListener(e -> refreshOutput());
        sortBtn.addActionListener(e -> {
            controller.sortStudentsByName();
            refreshOutput();
        });
        searchBtn.addActionListener(e -> searchStudent());

        refreshOutput();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addStudent() {
        boolean success = controller.addStudent(new Student(idField.getText(), nameField.getText()));
        JOptionPane.showMessageDialog(this, success ? "Student added successfully." : "Invalid or duplicate student.");
        refreshOutput();
    }

    private void searchStudent() {
        Student student = controller.searchStudentById(idField.getText());
        outputArea.setText(student == null ? "Student not found." : student.toString());
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder("Students\n--------\n");
        for (Student s : DataManager.students) {
            sb.append(s).append("\n");
        }
        outputArea.setText(sb.toString());
    }
}
