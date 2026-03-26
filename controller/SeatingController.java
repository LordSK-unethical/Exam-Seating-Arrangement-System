package controller;

import model.Seating;
import dao.SeatingDAO;
import java.util.List;

/**
 * SeatingController Class
 * Handles business logic for Seating operations
 */
public class SeatingController {
    private SeatingDAO seatingDAO;

    public SeatingController() {
        seatingDAO = new SeatingDAO();
    }

    /**
     * Generate seating arrangement
     * @return true if successful
     */
    public boolean generateSeating() {
        return seatingDAO.generateSeating();
    }

    /**
     * Get seating list
     * @return List of seating arrangements
     */
    public List<Seating> getSeatingList() {
        return seatingDAO.getSeatingList();
    }
}