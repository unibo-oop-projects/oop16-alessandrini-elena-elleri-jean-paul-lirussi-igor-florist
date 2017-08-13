package model;

import java.util.List;

/**
 * plants store.
 */
public interface Greenhouse {

    /**
     * @return the total number of flowers
     */
    int getNumFlowers();


    /**
     * sets the number of flowers.
     * @param numFlowers number of flowers
     */ 
    void setNumFlowers(int numFlowers);

    /**
     * @return the free space
     * (the flowers available)
     */
    int getNumFreeSpaces();

    /**
     * 
     * @param column the column of the position
     * @param line the line of the position
     * @return true if the position is free
     */
    boolean isFree(int column, int line);

    /**
     * 
     * @return list of plant
     */
    List<PlantImpl> getGreenHouse(); //deve ritornare lista di plant

    /**
     * 
     * @param roseNum number of roses.
     * @param tulipNum number of tulip.
     * @param daisyNum number of daisy.
     * @param lilyNum number of lily.
     * @param genericPTNum number of genericPlants.
     */
    void setAllFlowerNum(int roseNum, int tulipNum, int daisyNum, int lilyNum, int genericPTNum);
}
