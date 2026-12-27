import java.util.Locale;

// bir ogrencinin bilgilerini tek nesnede tutuyor. alanlar private, disaridan getter ile okunuyor
public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;

    public Student(int studentId, String name, String department, double gpa, int completedCredits) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCompletedCredits() {
        return completedCredits;
    }

    // println ile yazdirinca duzgun gorunsun diye
    // Locale.US koydum cunku turkce windows'ta 3.65 yerine 3,65 yaziyordu
    @Override
    public String toString() {
        return "Student{id=" + studentId
                + ", name='" + name + "'"
                + ", dept='" + department + "'"
                + ", gpa=" + String.format(Locale.US, "%.2f", gpa)
                + ", credits=" + completedCredits + "}";
    }
}
