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
    List<Plant> getPlant();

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
    void selectFlower(int pos);

    /**
     * This method updates {@link GreenhouseView}.
     * 
     */
    void computeGreenhouse();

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
    void addAPlanting(Planting p);

    /**
     * This method remove a {@link Planting} from model.
     * 
     * @param p
     *             {@link Planting} to remove 
     * 
     */
    void removePlanting(Planting p);

    /**
     * This method returns the {@link GreenhouseView}.
     * 
     * @return {@link GreenhouseView}
     */
    GreenhouseView getGreenhouseView();

    /**
     * This method loads the actual settings on the {@link GreenhouseView} and
     * do a {@link GreenhouseView #init()}.
     */
    void loadFromSettings();

    /**
     * This method return the {@link GreenhouseManager}.
     * 
     * @return {@link GreenhouseManager}
     */
    PlantingManager getPlantingManager();

    /**
     * This method open new frame with a calendar of all the {@link Plant}.
     */
    void greenhousePlan();

    /**
     * This method open new frame with all the {@link Plant} that have to pick
     * today.
     */
    void plantToPickToday();
}
