package model;

import java.time.LocalDate;
import java.time.Period;

/**
 * interface of the "planting a plant" act. 
 */
public interface Planting {

    /**
     * 
     * @return the Guest who buys the plant
     */
    Guest getGuest();

    /**
     * 
     * @return the plant planted.
     */
    Plant getPlant();

    /**
     * 
     * @return the dates of the this planting
     */
    Pair<LocalDate, LocalDate> getDates();

    /**
     * 
     * @return the period between the dates of the planting
     */
    Period getPeriod();

    /**
     * 
     * @return the period (the time expired) from the first planting until now
     */
    Period getTime();
}
