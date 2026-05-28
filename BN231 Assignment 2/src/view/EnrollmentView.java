package view;

import controller.EnrollmentController;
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
import model.DataManager;
import model.Enrollment;
import model.Student;
import model.UnitOffering;

public class EnrollmentView extends JFrame {

    private final JComboBox<Student> studentBox = new JComboBox<>();
    private final JComboBox<UnitOffering> offeringBox = new JComboBox<>();
    private final JTextArea outputArea = new JTextArea();
    private final EnrollmentController controller = new EnrollmentController();

    public EnrollmentView() {
        setTitle("Student Enrollment");
        setSize(680, 380);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        loadComboBoxes();

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        form.add(new JLabel("Student:"));
        form.add(studentBox);
        form.add(new JLabel("Unit Offering:"));
        form.add(offeringBox);

        JButton enrollBtn = new JButton("Enroll Student");
        JButton viewBtn = new JButton("View Report");
        form.add(enrollBtn);
        form.add(viewBtn);

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        enrollBtn.addActionListener(e -> enrollStudent());
        viewBtn.addActionListener(e -> outputArea.setText(controller.generateEnrollmentReport()));

        outputArea.setText(controller.generateEnrollmentReport());
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadComboBoxes() {
        for (Student s : DataManager.students) studentBox.addItem(s);
        for (UnitOffering o : DataManager.unitOfferings) offeringBox.addItem(o);
    }

    private void enrollStudent() {
        Student student = (Student) studentBox.getSelectedItem();
        UnitOffering offering = (UnitOffering) offeringBox.getSelectedItem();
        if (student == null || offering == null) {
            JOptionPane.showMessageDialog(this, "Please add students and unit offerings first.");
            return;
        }
        Enrollment enrollment = controller.createEnrollment(student, offering);
        JOptionPane.showMessageDialog(this, enrollment != null ? "Student enrolled successfully." : "Enrollment failed. Student may already be enrolled or class is full.");
        outputArea.setText(controller.generateEnrollmentReport());
    }
}
