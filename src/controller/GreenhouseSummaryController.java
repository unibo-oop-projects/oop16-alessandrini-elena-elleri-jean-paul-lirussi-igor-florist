package controller;

/**
 * 
 * This interface allows {@link GreenhouseSummaryView}
 * to view all the plants and their respective information.
 *
 */
public interface GreenhouseSummaryController {

    /**
     * This method select a {@link planting} from it's position.
     * 
     * @param pos
     *            position of selected {@link planting}
     */
    void selectPlanting(int pos);

    /**
     * This method remove the selected {@link planting}.
     */
    void removePlating();
}
