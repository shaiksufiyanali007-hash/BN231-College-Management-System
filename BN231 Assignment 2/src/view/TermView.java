package view;

import controller.TermController;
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
import model.Term;

public class TermView extends JFrame {

    private final JTextField idField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField yearField = new JTextField();
    private final JTextArea outputArea = new JTextArea();
    private final TermController controller = new TermController();

    public TermView() {
        setTitle("Term Management");
        setSize(550, 340);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(4, 2, 8, 8));
        form.add(new JLabel("Term ID:"));
        form.add(idField);
        form.add(new JLabel("Term Name:"));
        form.add(nameField);
        form.add(new JLabel("Year:"));
        form.add(yearField);

        JButton addBtn = new JButton("Add Term");
        JButton viewBtn = new JButton("View Terms");
        JButton searchBtn = new JButton("Search by ID");
        JButton sortBtn = new JButton("Sort by Year");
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

        addBtn.addActionListener(e -> addTerm());
        viewBtn.addActionListener(e -> refreshOutput());
        searchBtn.addActionListener(e -> searchTerm());
        sortBtn.addActionListener(e -> {
            controller.sortTermsByYearAndName();
            refreshOutput();
        });

        refreshOutput();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addTerm() {
        boolean success = controller.addTerm(new Term(idField.getText(), nameField.getText(), parseInt(yearField.getText(), 2026)));
        JOptionPane.showMessageDialog(this, success ? "Term added successfully." : "Invalid or duplicate term.");
        refreshOutput();
    }

    private void searchTerm() {
        Term term = controller.searchTermById(idField.getText());
        outputArea.setText(term == null ? "Term not found." : term.toString());
    }

    private void refreshOutput() {
        StringBuilder sb = new StringBuilder("Terms\n-----\n");
        for (Term t : DataManager.terms) {
            sb.append(t).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
