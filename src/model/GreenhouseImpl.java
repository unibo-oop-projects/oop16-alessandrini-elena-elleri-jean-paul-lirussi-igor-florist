package model;

import java.util.ArrayList;
import java.util.List;

/**
 * implementation of greenhouse.
 */
public class GreenhouseImpl implements Greenhouse {

    private int numFlowers;
    private int numRose;
    private int numTulip;
    private int numSunflower;
    private int numLily;
    private int numGenericPT;

    private final List<PlantImpl> listapiante;

    private static final int ROWS = 5; //rows available in the greenhouse
    private static final int COLUMNS = 8; //columns available in the greenhouse

    private static final int SPACEAVAILABLE = COLUMNS * ROWS; //lots available in the greenhouse

    GreenhouseImpl() {
        this.listapiante = new ArrayList<>();
    }

    @Override
    public int getNumFlowers() {
        this.updateTotalFlowersNum();
        return numFlowers;
    }

    @Override
    public void setNumFlowers(final int numFlowers) {
        this.numFlowers = numFlowers;
    }

    @Override
    public int getNumFreeSpaces() {
        this.updateTotalFlowersNum();
        return SPACEAVAILABLE - numFlowers;
    }

    /**
     * utilizzabile per sapere se non ci son piante .
     * o per controllo che non vadano sotto zero
     */
    @Override
    public boolean isEmpty() {
        this.updateTotalFlowersNum();
        if (this.getNumFlowers() < 0) {
            throw new IllegalArgumentException();
        }
            return this.getNumFlowers() == 0; //
    }



    @Override
    public List<PlantImpl> getGreenHouse() {
        // ritorna list of plant
        return this.listapiante; //errore finchè non lo inizializzo
    }

    @Override
    public void setAllFlowerNum(final int roseNum, final int tulipNum, final int sunflowerNum, final int lilyNum, final int genericPTNum) {
        if (roseNum < 0 || tulipNum < 0 || sunflowerNum < 0 || lilyNum < 0 ||  genericPTNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numRose = roseNum;
        this.numTulip = tulipNum;
        this.numSunflower = sunflowerNum;
        this.numLily = lilyNum;
        this.numGenericPT = genericPTNum;
    }

    @Override
    public int updateTotalFlowersNum() {
        numFlowers = (numRose + numTulip + numSunflower + numLily + numGenericPT);
        return numFlowers;
    }

    @Override
    public void setRoseNum(final int roseNum) {
        if (roseNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numRose = roseNum;
    }

    @Override
    public void setTulipNum(final int tulipNum) {
        if (tulipNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numTulip = tulipNum;
    }

    @Override
    public void setSunflowerNum(final int sunflowerNum) {
        if (sunflowerNum < 0) {
        throw new IllegalArgumentException();
        }
        this.numSunflower = sunflowerNum;
    }

    @Override
    public void setLilyNum(final int lilyNum) {
        if (lilyNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numLily = lilyNum;
    }

    @Override
    public void setGenericPTNum(final int genericPTNum) {
        if (genericPTNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numGenericPT = genericPTNum;
    }

    @Override
    public int getRoseNum() {
        return this.numRose;
    }

    @Override
    public int getTulipNum() {
        return this.numTulip;
    }

    @Override
    public int getSunflowerNum() {
        return this.numSunflower;
    }

    @Override
    public int getLilyNum() {
        return this.numLily;
    }

    @Override
    public int getGenericPTNum() {
        return this.numGenericPT;
    }


}
