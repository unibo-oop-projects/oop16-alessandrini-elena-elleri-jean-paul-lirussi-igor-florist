package controller;

import java.sql.Date;
import java.util.List;
import model.Plant;
import model.Planting;
import model.PlantingManager;
import view.GreenhouseView;

/**
 * An interface that connect the {@link GreenhouseView} and the {@link Greenhouse}.
 *
 */
public interface GreenhouseController {

    /**
     * This getter return a List of {@link Plant}.
     * 
     * @return List of {@link Plant}
     */
    List<Plant> getAllPlant();

    /**
     * This method sets selected dates.
     * 
     * @param from 
     *            {@link Date}
     * @param  to 
     *            {@link Date}
     *
     */
    void selectDates(Date from, Date to);

    /**
     * This method controls click on a button that represents a {@link Plant}.
     * It's used for plant a {@link Plant}.
     * 
     * @param pos
     *          int that represent the position
     */
    void selectPlant(int pos);

    /**
     * This method updates {@link GreenhouseView}.
     * 
     */
    void update();

    /**
     * This method is used when trying to plant a {@link Plant}.
     * 
     */
    void tryToPlant();

    /**
     * This method add to the model a new planted {@link Plant}.
     * 
     * @param p
     *          {@link Planting} to add
     * 
     */
    void addAPlant(Planting p);

    /**
     * This method remove a {@link Planting} from model.
     * 
     * @param p
     *             {@link Planting} to remove 
     * 
     */
    void removePlant(Planting p);

    /**
     * This getter return a List of all planted {@link Plant} informations.
     * 
     * @return List<String>
     *          that represents a list of {@link Plant} informations
     */
    List<String> getAllPlantAsString();

    /**
     * This method returns the {@link GreenhouseView}.
     * 
     * @return {@link GreenhouseView}
     */
    GreenhouseView getGreenhouseView();

    /**
     * This method updates {@link Greenhouse} and {@link GreenhouseView}.
     */
    void update();

    /**
     * This method delete all {@link Planting}.
     * 
     */
    void clearAll();

    /**
     * This method return the {@link GreenhouseManager}.
     * 
     * @return {@link GreenhouseManager}
     */
    PlantingManager getPlantingManager();

    /**
     * This method open new frame with all the {@link Plant} that have to pick
     * today.
     */
    void plantsToPickToday();
}
