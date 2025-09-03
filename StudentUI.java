import java.awt.*;
import javax.swing.*;

public class StudentUI extends JFrame {
    private DefaultListModel<Student> listModel;
    private JList<Student> studentList;
    private JTextField idField, nameField;

    public StudentUI() {
        setTitle("Student Management");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ResultSystem.loadData();
        listModel = new DefaultListModel<>();
        for (Student s : ResultSystem.students) listModel.addElement(s);

        studentList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(studentList);

        idField = new JTextField(10);
        nameField = new JTextField(10);

        JButton addBtn = new JButton("Add");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> addStudent());
        deleteBtn.addActionListener(e -> deleteStudent());
        refreshBtn.addActionListener(e -> refreshList());

        JPanel inputPanel = new JPanel(new GridLayout(2, 2));
        inputPanel.add(new JLabel("ID:")); inputPanel.add(idField);
        inputPanel.add(new JLabel("Name:")); inputPanel.add(nameField);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(addBtn); buttonPanel.add(deleteBtn); buttonPanel.add(refreshBtn);

        setLayout(new BorderLayout());
        add(scrollPane, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addStudent() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        if(id.isEmpty() || name.isEmpty()) {
            JOptionPane.showMessageDialog(this,"ID or Name cannot be empty!");
            return;
        }
        ResultSystem.students.add(new Student(id,name));
        ResultSystem.saveData();
        refreshList();
    }

    private void deleteStudent() {
        Student selected = studentList.getSelectedValue();
        if(selected!=null){
            ResultSystem.students.remove(selected);
            ResultSystem.saveData();
            refreshList();
        } else JOptionPane.showMessageDialog(this,"Select a student to delete!");
    }

    private void refreshList(){
        listModel.clear();
        for(Student s: ResultSystem.students) listModel.addElement(s);
    }
}
