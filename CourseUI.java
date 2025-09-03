import java.awt.*;
import javax.swing.*;

public class CourseUI extends JFrame {
    private DefaultListModel<Course> listModel;
    private JList<Course> courseList;
    private JTextField codeField, titleField, creditField;

    public CourseUI() {
        setTitle("Course Management");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ResultSystem.loadData(); // ensure data is loaded

        listModel = new DefaultListModel<>();
        for (Course c : ResultSystem.courses) listModel.addElement(c);

        courseList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(courseList);

        codeField = new JTextField(10);
        titleField = new JTextField(10);
        creditField = new JTextField(10);

        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> addCourse());
        deleteBtn.addActionListener(e -> deleteCourse());
        refreshBtn.addActionListener(e -> refreshList());

        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.add(new JLabel("Code:")); inputPanel.add(codeField);
        inputPanel.add(new JLabel("Title:")); inputPanel.add(titleField);
        inputPanel.add(new JLabel("Credit:")); inputPanel.add(creditField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn); buttonPanel.add(deleteBtn); buttonPanel.add(refreshBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addCourse() {
        try {
            String code = codeField.getText().trim();
            String title = titleField.getText().trim();
            int credit = Integer.parseInt(creditField.getText().trim());

            if(code.isEmpty() || title.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Code or Title cannot be empty!");
                return;
            }

            Course course = new Course(code, title, credit);
            ResultSystem.courses.add(course);
            ResultSystem.saveData();
            refreshList();

        } catch(NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Credit must be a number!");
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void deleteCourse() {
        Course selected = courseList.getSelectedValue();
        if (selected != null) {
            ResultSystem.courses.remove(selected);
            ResultSystem.saveData();
            refreshList();
        } else {
            JOptionPane.showMessageDialog(this, "Select a course to delete!");
        }
    }

    private void refreshList() {
        listModel.clear();
        for (Course c : ResultSystem.courses) listModel.addElement(c);
    }
}
