# Babcock University Course, Venue & Lecture Timetable

A Java desktop application that lists the lecture timetable for Babcock University. It shows which **course** holds in which **venue**, on which **day** and at what **time**, and it can export the whole timetable to an **Excel (.xlsx)** file.

**Course:** COS 201 Computer Programming I, 1st Semester 2026/2027
**Student:** Amechi Obinna Ebubechukwu (Information Technology, 300 Level)

![The timetable app window](screenshots/app_window.png)

---

## Features

- **Timetable table:** every lecture with its day, start time, end time, course code, course title, lecturer and venue.
- **Sorted automatically:** lectures are listed by day (Monday to Friday), then by start time.
- **Add a lecture:** pick a course, venue, day, start time and end time from drop-down lists and click **Add Lecture**.
- **Checks before adding:**
  - the end time must be after the start time;
  - the venue must be free. If another lecture is already booked in that venue at an overlapping time, the app shows a **Venue clash** warning and does not add it.
- **Delete a lecture:** click a row, then click **Delete Selected**.
- **Export to Excel:** click **Export to Excel** to save `Babcock_Timetable.xlsx` in the project folder, with a bold title and header row.
- **No extra libraries:** the GUI uses Java Swing and the Excel file is written with plain Java (`java.util.zip`), so it compiles with just the JDK.

---

## How to run

Requirements: the **Java JDK** (version 8 or newer).

1. Download or clone this repository.
2. Open **Command Prompt** and go to the project folder, for example:
   ```
   cd C:\Java\BabcockTimetable
   ```
3. Compile all the files:
   ```
   javac *.java
   ```
4. Run the app:
   ```
   java TimetableApp
   ```

---

## Design (UML)

### Analysis: what each class has and does

| Class | Has (data) | Does (methods) |
|---|---|---|
| **Course** | code, title, lecturer | shows its code, title and lecturer |
| **Venue** | name, capacity | shows its name and capacity |
| **Lecture** | a course, a venue, day, start time, end time | shows its details |
| **ExcelExporter** | (nothing stored) | saves the lectures to an .xlsx file |
| **TimetableApp** | lists of courses, venues and lectures; the window parts | add, delete, sort, check for clashes, export |

### Implementation: class diagram

`-` = private, `+` = public

```mermaid
classDiagram
    class Course {
        -String code
        -String title
        -String lecturer
        +Course(String code, String title, String lecturer)
        +getCode() String
        +getTitle() String
        +getLecturer() String
        +toString() String
    }
    class Venue {
        -String name
        -int capacity
        +Venue(String name, int capacity)
        +getName() String
        +getCapacity() int
        +toString() String
    }
    class Lecture {
        -Course course
        -Venue venue
        -String day
        -String startTime
        -String endTime
        +Lecture(Course course, Venue venue, String day, String startTime, String endTime)
        +getCourse() Course
        +getVenue() Venue
        +getDay() String
        +getStartTime() String
        +getEndTime() String
    }
    class ExcelExporter {
        +export(ArrayList~Lecture~ lectures, String fileName)$ void
    }
    class TimetableApp {
        -ArrayList~Course~ courses
        -ArrayList~Venue~ venues
        -ArrayList~Lecture~ lectures
        +main(String[] args)$ void
        -loadData() void
        -buildWindow() void
        -addLecture() void
        -deleteLecture() void
        -exportToExcel() void
        -refreshTable() void
        -insertInOrder(Lecture l) void
        -findClash(Lecture l) Lecture
    }
    JFrame <|-- TimetableApp : extends
    Lecture --> Course : has a
    Lecture --> Venue : has a
    TimetableApp --> Lecture : manages
    TimetableApp --> ExcelExporter : uses
```

### How the classes work together

1. `TimetableApp` creates the **Course** and **Venue** objects (`new Course(...)`, `new Venue(...)`).
2. Each **Lecture** object joins one Course and one Venue at a day and time.
3. `TimetableApp` keeps all lectures in an `ArrayList`, shows them in the table, and checks for clashes before adding a new one.
4. When you click **Export to Excel**, `TimetableApp` hands the list to `ExcelExporter`, which writes the `.xlsx` file.

### OOP concepts used

- **Classes and objects:** Course, Venue and Lecture are blueprints; each row in the timetable is an object.
- **Encapsulation:** the data members are `private` and are read through public getter methods.
- **Constructors:** every class uses a parameterized constructor to set its details when the object is created.
- **Inheritance:** `TimetableApp extends JFrame`, so the app *is* a window and inherits everything a window can do.

---

## Project files

| File | What it does |
|---|---|
| `Course.java` | The Course class |
| `Venue.java` | The Venue class |
| `Lecture.java` | The Lecture class (a course in a venue at a day and time) |
| `ExcelExporter.java` | Writes the timetable to an .xlsx file |
| `TimetableApp.java` | The main program and the window (GUI) |
| `screenshots/` | Screenshots of the app and the exported Excel file |

---

## Note on the data

The course list is the IT 300 Level, 1st Semester 2026/2027 course list. Lecturers marked **TBC** are still to be confirmed. The venue names and the lecture days and times are **sample data**. To change them, edit the `loadData()` method in `TimetableApp.java`, or add and delete lectures in the app.
