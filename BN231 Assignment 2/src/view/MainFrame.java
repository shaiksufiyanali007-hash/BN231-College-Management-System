package view;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("College Management System");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        JButton studentBtn = new JButton("Manage Students");
        JButton unitBtn = new JButton("Manage Units");
        JButton instructorBtn = new JButton("Manage Instructors");
        JButton termBtn = new JButton("Manage Terms");
        JButton offeringBtn = new JButton("Manage Unit Offerings");
        JButton enrollmentBtn = new JButton("Enroll Students");
        JButton reportBtn = new JButton("Enrollment Reports");
        JButton aboutBtn = new JButton("About CMS");

        add(studentBtn);
        add(unitBtn);
        add(instructorBtn);
        add(termBtn);
        add(offeringBtn);
        add(enrollmentBtn);
        add(reportBtn);
        add(aboutBtn);

        studentBtn.addActionListener(e -> new StudentView());
        unitBtn.addActionListener(e -> new UnitView());
        instructorBtn.addActionListener(e -> new InstructorView());
        termBtn.addActionListener(e -> new TermView());
        offeringBtn.addActionListener(e -> new UnitOfferingView());
        enrollmentBtn.addActionListener(e -> new EnrollmentView());
        reportBtn.addActionListener(e -> new EnrollmentTableView());
        aboutBtn.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "BN231 College Management System\nMVC + ArrayList + File I/O + JUnit + Search/Sort"));

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
