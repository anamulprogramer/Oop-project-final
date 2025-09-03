import java.io.Serializable;

public class Result implements Serializable {
    private Student student;
    private Course course;
    private double marks;
    private String grade;

    public Result(Student student, Course course, double marks) {
        this.student = student;
        this.course = course;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    private String calculateGrade(double marks) {
        if (marks >= 80) return "A+";
        else if (marks >= 70) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else return "F";
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }

    public void setMarks(double marks) {
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    @Override
    public String toString() {
        return student.getName() + " | " + course.getTitle() + " | Marks: " + marks + " | Grade: " + grade;
    }
}
