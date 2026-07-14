import java.util.Date;
class Student {
    private String studentId;
    private String name;
    private Date dateOfBirth;
    private String stream;
    private int year;

    public Student(String studentId, String name, Date dateOfBirth, String stream, int year) {
        this.studentId = studentId;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.stream = stream;
        this.year = year;
    }

    public void register() {
        System.out.println("Student registered: " + name + " | Stream: " + stream + " | Year: " + year);
    }
}

// 2. Course Class
class Course {
    private String courseId;
    private String courseName;

    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }
}

// 3. Enrollment Class
class Enrollment {
    private String enrollmentId;
    public Enrollment(String enrollmentId) { this.enrollmentId = enrollmentId; }

    public void updateGrade(String grade) { System.out.println("Grade updated to: " + grade); }
}

// 4. ReportGenerator Class
class ReportGenerator {
    public void generateTranscript(Student s) {
        System.out.println("Transcript generated successfully for the student.");
    }
}

// 5. Main System Class
public class StudentManagementSystem {
    public static void main(String[] args) {
        System.out.println("--- System Initialized ---");


        Student s1 = new Student("S001", "Kamal Perera", new Date(), "Bio Science", 2026);
        s1.register();


        ReportGenerator report = new ReportGenerator();
        report.generateTranscript(s1);

        System.out.println("--- Task completed successfully ---");
    }

}
