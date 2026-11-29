// Lecture.java
// A Lecture joins a Course and a Venue together at a day and time.
// Example: COSC 201 holds in Computer Lab 1 on Monday, 08:00 - 10:00.

public class Lecture {

    // ===== Data members (what a lecture HAS) =====
    private Course course;      // WHICH course (an object of the Course class)
    private Venue venue;        // WHERE it holds (an object of the Venue class)
    private String day;         // e.g. "Monday"
    private String startTime;   // e.g. "08:00"
    private String endTime;     // e.g. "10:00"

    // ===== Constructor =====
    public Lecture(Course course, Venue venue, String day, String startTime, String endTime) {
        this.course = course;
        this.venue = venue;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // ===== Methods (what a lecture DOES) =====
    public Course getCourse() {
        return course;
    }

    public Venue getVenue() {
        return venue;
    }

    public String getDay() {
        return day;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}
