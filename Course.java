// Course.java
// A Course is one subject taught at Babcock University, e.g. COSC 201.

public class Course {

    // ===== Data members (what a course HAS) =====
    private String code;        // e.g. "COSC 201"
    private String title;       // e.g. "Computer Programming I"
    private String lecturer;    // who teaches it

    // ===== Constructor: fills in the details when a new Course is created =====
    // Example: Course c = new Course("COSC 201", "Computer Programming I", "Lecturer's name");
    public Course(String code, String title, String lecturer) {
        this.code = code;           // "this.code" = the course's own box, "code" = the value passed in
        this.title = title;
        this.lecturer = lecturer;
    }

    // ===== Methods (what a course DOES) =====

    // Getters: hand back a detail, because the data members are private
    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLecturer() {
        return lecturer;
    }

    // Controls how a course shows up in the drop-down list in the app
    public String toString() {
        return code + " - " + title;
    }
}
