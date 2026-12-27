// bir kayit istegi: hangi ogrenci, hangi ders, ne zaman
// requestTime long cunku zaman degerleri int'e sigmayabilir
public class RegistrationRequest {
    private int studentId;
    private String courseCode;
    private long requestTime;

    public RegistrationRequest(int studentId, String courseCode, long requestTime) {
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.requestTime = requestTime;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public long getRequestTime() {
        return requestTime;
    }

    @Override
    public String toString() {
        return "RegistrationRequest{studentId=" + studentId
                + ", course='" + courseCode + "'"
                + ", requestTime=" + requestTime + "}";
    }
}
