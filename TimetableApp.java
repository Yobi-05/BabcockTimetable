// TimetableApp.java
// The main program. It opens a window showing the Babcock University
// course, venue and lecture timetable. You can:
//   - add a lecture (pick course, venue, day and time, then click Add)
//   - delete a lecture (click a row, then click Delete)
//   - export the whole timetable to an Excel file (.xlsx)
//
// To run it (in Command Prompt, inside the project folder):
//   javac *.java
//   java TimetableApp

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class TimetableApp extends JFrame {   // "extends JFrame" = this class IS a window (inheritance)

    public static void main(String[] args) {
        // Make the window look like a normal Windows app
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // If it fails, Java just uses its default look. No problem.
        }

        TimetableApp app = new TimetableApp();   // create the window (an object)
        app.setVisible(true);                    // show it on screen
    }

    // ===== Data members (what the app HAS) =====

    // The lists that hold all our objects
    private ArrayList<Course> courses = new ArrayList<Course>();
    private ArrayList<Venue> venues = new ArrayList<Venue>();
    private ArrayList<Lecture> lectures = new ArrayList<Lecture>();

    // The choices shown in the drop-down lists
    private String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday"};
    private String[] times = {"08:00", "09:00", "10:00", "11:00", "12:00", "13:00",
                              "14:00", "15:00", "16:00", "17:00", "18:00"};

    // The parts of the window we need to reach later
    private JComboBox<Course> courseBox;
    private JComboBox<Venue> venueBox;
    private JComboBox<String> dayBox;
    private JComboBox<String> startBox;
    private JComboBox<String> endBox;
    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel statusLabel;

    // ===== Constructor: runs once, when the window is created =====
    public TimetableApp() {
        setTitle("Babcock University Lecture Timetable");
        setSize(1150, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // clicking X closes the program
        setLocationRelativeTo(null);                       // open in the middle of the screen

        loadData();       // 1. create the courses, venues and lectures
        buildWindow();    // 2. build the buttons, drop-downs and table
        refreshTable();   // 3. show the lectures in the table
    }

    // ===== Methods (what the app DOES) =====

    // Creates the Course, Venue and Lecture objects the app starts with
    private void loadData() {
        // --- Courses: IT 300 Level, 1st Semester 2026/2027 ---
        Course cosc201 = new Course("COSC 201", "Computer Programming I", "TBC");
        Course ift301 = new Course("IFT 301", "Web Application Development", "Samuel Idowu");
        Course ift310 = new Course("IFT 310", "Mobile Application Development", "Samuel Idowu");
        Course ift323 = new Course("IFT 323", "Database Design and Programming", "TBC");
        Course ict305 = new Course("ICT 305", "Data Communication Systems & Networks", "Prof. Ajaegbu C. & Adediran O.");
        Course cosc423 = new Course("COSC 423", "Artificial Intelligence", "Nzenwata U.J.");
        Course itgy315 = new Course("ITGY 315", "Penetration Testing", "TBC");
        Course csc325 = new Course("CSC 325", "Machine Learning", "Clarkson Iyogun");
        Course gst317 = new Course("GST 317", "Fundamentals of Christian Faith", "TBC");

        courses.add(cosc201);
        courses.add(ift301);
        courses.add(ift310);
        courses.add(ift323);
        courses.add(ict305);
        courses.add(cosc423);
        courses.add(itgy315);
        courses.add(csc325);
        courses.add(gst317);

        // --- Venues (SAMPLE names: change them to the real Babcock venues) ---
        Venue hall1 = new Venue("Lecture Hall 1", 200);
        Venue hall2 = new Venue("Lecture Hall 2", 150);
        Venue lab1 = new Venue("Computer Lab 1", 60);
        Venue lab2 = new Venue("Computer Lab 2", 60);
        Venue auditorium = new Venue("Main Auditorium", 500);

        venues.add(hall1);
        venues.add(hall2);
        venues.add(lab1);
        venues.add(lab2);
        venues.add(auditorium);

        // --- Lectures (SAMPLE days and times: change them to the real timetable) ---
        insertInOrder(new Lecture(cosc201, hall1, "Monday", "08:00", "10:00"));
        insertInOrder(new Lecture(ift301, lab1, "Monday", "10:00", "12:00"));
        insertInOrder(new Lecture(ict305, hall2, "Monday", "13:00", "15:00"));
        insertInOrder(new Lecture(ift323, lab2, "Tuesday", "08:00", "10:00"));
        insertInOrder(new Lecture(cosc423, hall1, "Tuesday", "10:00", "12:00"));
        insertInOrder(new Lecture(ift310, lab1, "Wednesday", "08:00", "10:00"));
        insertInOrder(new Lecture(itgy315, lab2, "Wednesday", "12:00", "14:00"));
        insertInOrder(new Lecture(csc325, hall2, "Thursday", "10:00", "12:00"));
        insertInOrder(new Lecture(gst317, auditorium, "Friday", "08:00", "10:00"));
        insertInOrder(new Lecture(cosc201, lab1, "Friday", "10:00", "12:00"));
    }

    // Builds everything you see in the window
    private void buildWindow() {
        setLayout(new BorderLayout(10, 10));

        // ---------- TOP: heading + the "add a lecture" form ----------
        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setBorder(BorderFactory.createEmptyBorder(12, 16, 0, 16));

        JLabel heading = new JLabel("Babcock University - Course, Venue & Lecture Timetable");
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subheading = new JLabel("IT 300 Level  |  1st Semester 2026/2027");
        subheading.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subheading.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Drop-down lists, filled from our lists and arrays
        courseBox = new JComboBox<Course>();
        for (int i = 0; i < courses.size(); i++) {
            courseBox.addItem(courses.get(i));
        }

        venueBox = new JComboBox<Venue>();
        for (int i = 0; i < venues.size(); i++) {
            venueBox.addItem(venues.get(i));
        }

        dayBox = new JComboBox<String>(days);
        startBox = new JComboBox<String>(times);
        endBox = new JComboBox<String>(times);
        endBox.setSelectedIndex(2);   // start the "End" box at 10:00

        JButton addButton = new JButton("Add Lecture");
        addButton.addActionListener(e -> addLecture());   // when clicked, run addLecture()

        // Row 1 of the form: course and venue
        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        row1.add(new JLabel("Course:"));
        row1.add(courseBox);
        row1.add(new JLabel("Venue:"));
        row1.add(venueBox);
        row1.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Row 2 of the form: day, start, end and the Add button
        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        row2.add(new JLabel("Day:"));
        row2.add(dayBox);
        row2.add(new JLabel("Start:"));
        row2.add(startBox);
        row2.add(new JLabel("End:"));
        row2.add(endBox);
        row2.add(addButton);
        row2.setAlignmentX(Component.LEFT_ALIGNMENT);

        top.add(heading);
        top.add(subheading);
        top.add(Box.createVerticalStrut(10));
        top.add(row1);
        top.add(row2);
        add(top, BorderLayout.NORTH);

        // ---------- MIDDLE: the timetable table ----------
        String[] columns = {"Day", "Start", "End", "Course Code", "Course Title", "Lecturer", "Venue"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null);   // stop people typing into the cells
        table.setRowHeight(26);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getColumnModel().getColumn(4).setPreferredWidth(260);
        table.getColumnModel().getColumn(5).setPreferredWidth(220);

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 16, 0, 16), scroll.getBorder()));
        add(scroll, BorderLayout.CENTER);

        // ---------- BOTTOM: delete, export and a status message ----------
        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> deleteLecture());

        JButton exportButton = new JButton("Export to Excel");
        exportButton.addActionListener(e -> exportToExcel());

        statusLabel = new JLabel(" ");

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        bottom.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));
        bottom.add(deleteButton);
        bottom.add(exportButton);
        bottom.add(Box.createHorizontalStrut(16));
        bottom.add(statusLabel);
        add(bottom, BorderLayout.SOUTH);
    }

    // Runs when "Add Lecture" is clicked
    private void addLecture() {
        Course course = (Course) courseBox.getSelectedItem();
        Venue venue = (Venue) venueBox.getSelectedItem();
        String day = (String) dayBox.getSelectedItem();
        String start = (String) startBox.getSelectedItem();
        String end = (String) endBox.getSelectedItem();

        // Check 1: the lecture must end after it starts
        if (hour(end) <= hour(start)) {
            JOptionPane.showMessageDialog(this, "The end time must be after the start time.",
                    "Check the time", JOptionPane.WARNING_MESSAGE);
            return;   // stop here, don't add it
        }

        Lecture newLecture = new Lecture(course, venue, day, start, end);

        // Check 2: the venue must be free at that time
        Lecture clash = findClash(newLecture);
        if (clash != null) {
            JOptionPane.showMessageDialog(this,
                    venue.getName() + " is already booked on " + day + " from "
                            + clash.getStartTime() + " to " + clash.getEndTime()
                            + " for " + clash.getCourse().getCode() + ".",
                    "Venue clash", JOptionPane.WARNING_MESSAGE);
            return;
        }

        insertInOrder(newLecture);
        refreshTable();
        statusLabel.setText("Added " + course.getCode() + " on " + day + " at " + start + ".");
    }

    // Runs when "Delete Selected" is clicked
    private void deleteLecture() {
        int row = table.getSelectedRow();   // -1 means no row is selected

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Click a lecture in the table first, then click Delete.");
        } else {
            Lecture removed = lectures.remove(row);
            refreshTable();
            statusLabel.setText("Deleted " + removed.getCourse().getCode() + " on " + removed.getDay() + ".");
        }
    }

    // Runs when "Export to Excel" is clicked
    private void exportToExcel() {
        String fileName = "Babcock_Timetable.xlsx";

        try {
            ExcelExporter.export(lectures, fileName);
            String fullPath = new File(fileName).getAbsolutePath();
            JOptionPane.showMessageDialog(this, "Timetable saved to:\n" + fullPath,
                    "Exported", JOptionPane.INFORMATION_MESSAGE);
            statusLabel.setText("Exported " + lectures.size() + " lectures to " + fileName + ".");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not save the file. If it is open in Excel, close it and try again.",
                    "Export failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Clears the table and fills it again from the lectures list
    private void refreshTable() {
        tableModel.setRowCount(0);

        for (int i = 0; i < lectures.size(); i++) {
            Lecture lec = lectures.get(i);
            tableModel.addRow(new Object[] {
                    lec.getDay(),
                    lec.getStartTime(),
                    lec.getEndTime(),
                    lec.getCourse().getCode(),
                    lec.getCourse().getTitle(),
                    lec.getCourse().getLecturer(),
                    lec.getVenue().getName()
            });
        }

        statusLabel.setText(lectures.size() + " lectures in the timetable.");
    }

    // Puts a new lecture in the right place, so the list stays sorted by day, then time
    private void insertInOrder(Lecture newLecture) {
        int position = lectures.size();   // by default, add it at the end

        for (int i = 0; i < lectures.size(); i++) {
            if (comesBefore(newLecture, lectures.get(i))) {
                position = i;   // found the first lecture that should come after it
                break;
            }
        }
        lectures.add(position, newLecture);
    }

    // Returns true if lecture a should be listed before lecture b
    private boolean comesBefore(Lecture a, Lecture b) {
        int dayA = dayNumber(a.getDay());
        int dayB = dayNumber(b.getDay());

        if (dayA != dayB) {
            return dayA < dayB;                                    // earlier day first
        }
        return hour(a.getStartTime()) < hour(b.getStartTime());   // same day: earlier time first
    }

    // Looks for a lecture in the same venue, on the same day, at an overlapping time
    private Lecture findClash(Lecture newLecture) {
        for (int i = 0; i < lectures.size(); i++) {
            Lecture old = lectures.get(i);

            boolean sameDay = old.getDay().equals(newLecture.getDay());
            boolean sameVenue = old.getVenue().getName().equals(newLecture.getVenue().getName());
            boolean overlaps = hour(newLecture.getStartTime()) < hour(old.getEndTime())
                    && hour(old.getStartTime()) < hour(newLecture.getEndTime());

            if (sameDay && sameVenue && overlaps) {
                return old;   // found a clash
            }
        }
        return null;   // null = no clash found
    }

    // Turns a day name into a number: Monday = 0, Tuesday = 1 ...
    private int dayNumber(String day) {
        for (int i = 0; i < days.length; i++) {
            if (days[i].equals(day)) {
                return i;
            }
        }
        return days.length;
    }

    // Turns "08:00" into the number 8
    private int hour(String time) {
        return Integer.parseInt(time.substring(0, 2));
    }
}
