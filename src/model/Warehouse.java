package model;

/**
 * interface for the warehouse.
 */
public interface Warehouse {

    //water
    void addWaterUsed(int liters);

    int getWaterUsed();

    boolean resetWaterUsed();

    //fertilizer
    void addFertilizerUsed(int liters);

    int getFertilizerUsed();

    boolean resetFertilizerUsed();

    /**
     * 
     * @return the total plants picked.
     */
    int getTotalPlantsPicked();

    //ADD plants picked
    /**
     * @param num the number of flower of this type picked.
     */
    void addRosePicked(int num);

    /**
     * @param num the number of flower of this type picked.
     */
    void addTulipPicked(int num);

    /**
     * @param num the number of flower of this type picked.
     */
    void addSunfloewrPicked(int num);

    /**
     * @param num the number of flower of this type picked.
     */
    void addLilyPicked(int num);

    /**
     * @param num the number of flower of this type picked.
     */
    void addGenericPicked(int num);

    
    //GETTER plants picked
    /**
     * gets the total number of this flower picked.
     * @return number of flowers picked
     */
    int getRosePicked();

    /**
     * gets the total number of this flower picked.
     * @return number of flowers picked
     */
    int getTulipPicked();

    /**
     * gets the total number of this flower picked.
     * @return number of flowers picked
     */
    int getSunflowerPicked();

    /**
     * gets the total number of this flower picked.
     * @return number of flowers picked
     */
    int getLilyPicked();

    /**
     * gets the total number of this flower picked.
     * @return number of flowers picked
     */
    int getGenericPicked();

}
