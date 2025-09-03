import javax.swing.*;
import java.awt.*;

public class ResultUI extends JFrame {
    private DefaultListModel<Result> listModel;
    private JList<Result> resultList;
    private JComboBox<Student> studentBox;
    private JComboBox<Course> courseBox;
    private JTextField marksField, searchField;

    public ResultUI() {
        setTitle("Result Management");
        setSize(550, 400);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ResultSystem.loadData();

        listModel = new DefaultListModel<>();
        for (Result r : ResultSystem.results) listModel.addElement(r);

        resultList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(resultList);

        studentBox = new JComboBox<>(ResultSystem.students.toArray(new Student[0]));
        courseBox = new JComboBox<>(ResultSystem.courses.toArray(new Course[0]));
        marksField = new JTextField(10);
        searchField = new JTextField(10);

        JButton addBtn = new JButton("Add Result");
        JButton refreshBtn = new JButton("Refresh");
        JButton searchBtn = new JButton("Search by Student ID");
        JButton gpaBtn = new JButton("Calculate GPA");

        addBtn.addActionListener(e -> addResult());
        refreshBtn.addActionListener(e -> refreshList());
        searchBtn.addActionListener(e -> searchByStudent());
        gpaBtn.addActionListener(e -> calculateGPA());

        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Student:")); inputPanel.add(studentBox);
        inputPanel.add(new JLabel("Course:")); inputPanel.add(courseBox);
        inputPanel.add(new JLabel("Marks:")); inputPanel.add(marksField);
        inputPanel.add(new JLabel("Search Student ID:")); inputPanel.add(searchField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn);
        buttonPanel.add(refreshBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(gpaBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addResult() {
        try {
            Student s = (Student) studentBox.getSelectedItem();
            Course c = (Course) courseBox.getSelectedItem();
            double marks = Double.parseDouble(marksField.getText());

            Result r = new Result(s, c, marks);
            ResultSystem.results.add(r);
            ResultSystem.saveData();
            refreshList();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void searchByStudent() {
        String searchId = searchField.getText().trim();
        listModel.clear();
        for (Result r : ResultSystem.results) {
            if (r.getStudent().getId().equalsIgnoreCase(searchId)) {
                listModel.addElement(r);
            }
        }
    }

    private void calculateGPA() {
        String searchId = searchField.getText().trim();
        for (Student s : ResultSystem.students) {
            if (s.getId().equalsIgnoreCase(searchId)) {
                double gpa = ResultSystem.calculateGPA(s);
                JOptionPane.showMessageDialog(this,
                        "Student: " + s.getName() + "\nGPA: " + String.format("%.2f", gpa));
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Student not found!");
    }

    private void refreshList() {
        listModel.clear();
        for (Result r : ResultSystem.results) listModel.addElement(r);
    }
}
