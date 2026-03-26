package model;

/**
 * Hall Model Class
 * Represents an exam hall with capacity
 */
public class Hall {
    private int id;
    private int capacity;

    // Default constructor
    public Hall() {
    }

    // Parameterized constructor
    public Hall(int capacity) {
        this.capacity = capacity;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Hall{id=" + id + ", capacity=" + capacity + "}";
    }
}