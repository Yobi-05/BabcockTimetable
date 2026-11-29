// Venue.java
// A Venue is a place where lectures hold, e.g. a lecture hall or a computer lab.

public class Venue {

    // ===== Data members (what a venue HAS) =====
    private String name;        // e.g. "Computer Lab 1"
    private int capacity;       // how many students it can hold

    // ===== Constructor =====
    // Example: Venue v = new Venue("Computer Lab 1", 60);
    public Venue(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // ===== Methods (what a venue DOES) =====
    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    // Controls how a venue shows up in the drop-down list in the app
    public String toString() {
        return name + " (" + capacity + " seats)";
    }
}
