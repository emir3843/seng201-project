// ders birakma kaydi: hangi ogrenci hangi dersi ne zaman birakti
public class DropRecord {
    private int studentId;
    private String courseCode;
    private long dropTime;

    public DropRecord(int studentId, String courseCode, long dropTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getDropTime() {
        return dropTime;
    }

    @Override
    public String toString() {
        return "DropRecord{studentId=" + studentId
                + ", course='" + courseCode + "'"
                + ", dropTime=" + dropTime + "}";
    }
}
