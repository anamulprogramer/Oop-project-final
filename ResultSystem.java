import java.io.*;
import java.util.*;

public class ResultSystem {
    public static ArrayList<Student> students = new ArrayList<>();
    public static ArrayList<Course> courses = new ArrayList<>();
    public static ArrayList<Result> results = new ArrayList<>();

    @SuppressWarnings("unchecked")
    public static void loadData() {
        students = (ArrayList<Student>) loadFromFile("students.dat");
        courses = (ArrayList<Course>) loadFromFile("courses.dat");
        results = (ArrayList<Result>) loadFromFile("results.dat");
    }

    public static void saveData() {
        saveToFile("students.dat", students);
        saveToFile("courses.dat", courses);
        saveToFile("results.dat", results);
    }

    private static void saveToFile(String filename, Object obj) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(obj);
        } catch (Exception e) { e.printStackTrace(); }
    }

    private static Object loadFromFile(String filename) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return ois.readObject();
        } catch (Exception e) { return new ArrayList<>(); }
    }

    public static double calculateGPA(Student student) {
        double totalPoints = 0;
        int totalCredits = 0;

        for (Result r : results) {
            if (r.getStudent().getId().equals(student.getId())) {
                int credit = r.getCourse().getCredit();
                totalCredits += credit;
                totalPoints += credit * gradeToPoint(r.getGrade());
            }
        }
        return totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
    }

    private static double gradeToPoint(String grade) {
        switch (grade) {
            case "A+": return 4.0;
            case "A": return 3.7;
            case "B": return 3.0;
            case "C": return 2.0;
            default: return 0.0;
        }
    }
}
