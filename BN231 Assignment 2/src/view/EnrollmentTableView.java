package view;

import controller.EnrollmentController;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.DataManager;
import model.Enrollment;

public class EnrollmentTableView extends JFrame {

    private final DefaultTableModel tableModel;
    private final EnrollmentController controller = new EnrollmentController();

    public EnrollmentTableView() {
        setTitle("Enrollment History and Reports");
        setSize(850, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columns = {"Enrollment ID", "Student ID", "Student Name", "Offering ID", "Unit Code", "Unit Name", "Instructor", "Term", "Date"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton refreshBtn = new JButton("Refresh All");
        JButton filterStudentBtn = new JButton("Filter by Student ID");
        JButton filterOfferingBtn = new JButton("Filter by Offering ID");
        JButton reportBtn = new JButton("Show Text Report");
        JPanel buttons = new JPanel();
        buttons.add(refreshBtn);
        buttons.add(filterStudentBtn);
        buttons.add(filterOfferingBtn);
        buttons.add(reportBtn);
        add(buttons, BorderLayout.SOUTH);

        refreshBtn.addActionListener(e -> loadAll());
        filterStudentBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Enter Student ID:");
            loadRows(controller.getEnrollmentsByStudent(id));
        });
        filterOfferingBtn.addActionListener(e -> {
            String id = JOptionPane.showInputDialog(this, "Enter Offering ID:");
            loadRows(controller.getEnrollmentsByOffering(id));
        });
        reportBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, controller.generateEnrollmentReport()));

        loadAll();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void loadAll() {
        loadRows(DataManager.enrollments);
    }

    private void loadRows(java.util.List<Enrollment> enrollments) {
        tableModel.setRowCount(0);
        for (Enrollment e : enrollments) {
            tableModel.addRow(new Object[]{
                    e.getEnrollmentId(),
                    e.getStudent().getStudentId(),
                    e.getStudent().getName(),
                    e.getUnitOffering().getOfferingId(),
                    e.getUnitOffering().getUnit().getCode(),
                    e.getUnitOffering().getUnit().getName(),
                    e.getUnitOffering().getInstructor().getName(),
                    e.getUnitOffering().getTerm().getTermName() + " " + e.getUnitOffering().getTerm().getYear(),
                    e.getEnrollmentDate()
            });
        }
    }
}
