package view;
/**
 * "button" that displays information about the plant.
 *
 */
public interface PlantButton {
    /**
     * sets the status color of a plant.
     * @param status
     *              status of a plant (free or planted)
     */
    void setStatus(boolean status);
    /**
     * gets the type of plant associated with the button.
     */
    String getType();
}