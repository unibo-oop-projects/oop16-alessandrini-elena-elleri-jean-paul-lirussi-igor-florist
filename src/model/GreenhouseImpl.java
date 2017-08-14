package model;

import java.util.List;

/**
 * implementation of greenhouse.
 */
public class GreenhouseImpl implements Greenhouse {

    private int numFlowers;
    private int numRose;
    private int numTulip;
    private int numDaisy;
    private int numLily;
    private int numGenericPT;

    private List<PlantImpl> listapiante;

    private static final int ROWS = 5; //rows available in the greenhouse
    private static final int COLUMNS = 8; //columns available in the greenhouse

    private static final int SPACEAVAILABLE = COLUMNS * ROWS; //lots available in the greenhouse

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
    public void setAllFlowerNum(final int roseNum, final int tulipNum, final int daisyNum, final int lilyNum, final int genericPTNum) {
        if (roseNum < 0 || tulipNum < 0 || daisyNum < 0 || lilyNum < 0 ||  genericPTNum < 0) {
            throw new IllegalArgumentException();
        }
        this.numRose = roseNum;
        this.numTulip = tulipNum;
        this.numDaisy = daisyNum;
        this.numLily = lilyNum;
        this.numGenericPT = genericPTNum;
    }

    @Override
    public int updateTotalFlowersNum() {
        numFlowers = (numRose + numTulip + numDaisy + numLily + numGenericPT);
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
    public void setDaisyNum(final int daisyNum) {
        if (daisyNum < 0) {
        throw new IllegalArgumentException();
        }
        this.numDaisy = daisyNum;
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
    public int getDaisyNum() {
        return this.numDaisy;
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
