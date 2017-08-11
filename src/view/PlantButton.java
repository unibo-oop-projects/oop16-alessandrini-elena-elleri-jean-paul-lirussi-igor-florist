package view;
/**
 * "button" that displays information about the plant.
 *
 */
public interface PlantButton {
    /**
     * allows to set the state of a plant.
     * @param state
     *              state of a plant (free or planted)
     */
    void setStatus(boolean state);
    /**
     * gets the type of plant associated with the button.
     */
    String getType(String type);
}