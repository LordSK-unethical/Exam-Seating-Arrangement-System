package controller;

import model.Hall;
import dao.HallDAO;

/**
 * HallController Class
 * Handles business logic for Hall operations
 */
public class HallController {
    private HallDAO hallDAO;

    public HallController() {
        hallDAO = new HallDAO();
    }

    /**
     * Save hall capacity
     * @param capacity Hall capacity
     * @return true if successful
     */
    public boolean saveHallCapacity(int capacity) {
        // Validation
        if (capacity <= 0) {
            System.out.println("Capacity must be greater than 0!");
            return false;
        }

        Hall hall = new Hall(capacity);
        return hallDAO.saveHall(hall);
    }

    /**
     * Get current hall capacity
     * @return Hall object or null
     */
    public Hall getHall() {
        return hallDAO.getHall();
    }
}