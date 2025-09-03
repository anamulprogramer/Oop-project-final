import java.io.Serializable;

public class Course implements Serializable {
    private String code;
    private String title;
    private int credit;

    public Course(String code, String title, int credit) {
        this.code = code;
        this.title = title;
        this.credit = credit;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getCredit() { return credit; }

    public void setTitle(String title) { this.title = title; }
    public void setCredit(int credit) { this.credit = credit; }

    @Override
    public String toString() {
        return code + " - " + title + " (" + credit + " cr)";
    }
}
