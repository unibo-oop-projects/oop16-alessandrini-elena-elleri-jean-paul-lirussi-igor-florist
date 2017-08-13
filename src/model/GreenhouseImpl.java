package model;

import java.util.Collections;
import java.util.List;

/**
 * implementation of greenhouse.
 */
public class GreenhouseImpl implements Greenhouse {

    private int numFlowers;
    private List<PlantImpl> listapiante;
    private static final int ROWS = 5; //rows available in the greenhouse
    private static final int COLUMNS = 8; //columns available in the greenhouse

    private static final int SPACEAVAILABLE = COLUMNS * ROWS; //lots available in the greenhouse

    @Override
    public int getNumFlowers() {
        return numFlowers;
    }

    @Override
    public void setNumFlowers(final int numFlowers) {
        this.numFlowers = numFlowers;
    }

    @Override
    public int getNumFreeSpaces() {
        return SPACEAVAILABLE - numFlowers;
    }

    @Override
    public boolean isFree(final int column, final int row) {
        if (column > COLUMNS || row > ROWS) {
            throw new IllegalArgumentException();
        }
        //controllo se spazio vuoto o fiore
        return true;
    }

    @Override
    public List<PlantImpl> getGreenHouse() {
        // ritorna list of plant
        return this.listapiante; //errore finchè non lo inizializzo
    }

    @Override
    public void setAllFlowerNum(final int roseNum, final int tulipNum, final int daisyNum, final int lilyNum, final int genericPTNum) {
        // setta dentro Planting Manager i fiori presenti

    }

}
