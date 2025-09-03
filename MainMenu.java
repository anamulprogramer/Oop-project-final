import javax.swing.*;

public class MainMenu extends JFrame {
    public MainMenu() {
        setTitle("Student Result Management System");
        setSize(300, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton studentBtn = new JButton("Add Students");
        JButton courseBtn = new JButton("Add Courses");
        JButton resultBtn = new JButton("Manage Results");
        JButton exitBtn = new JButton("Exit");

        studentBtn.addActionListener(e -> new StudentUI().setVisible(true));
        courseBtn.addActionListener(e -> new CourseUI().setVisible(true));
        resultBtn.addActionListener(e -> new ResultUI().setVisible(true));
        exitBtn.addActionListener(e -> {
            ResultSystem.saveData();
            System.exit(0);
        });

        JPanel panel = new JPanel();
        panel.add(studentBtn);
        panel.add(courseBtn);
        panel.add(resultBtn);
        panel.add(exitBtn);

        add(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
