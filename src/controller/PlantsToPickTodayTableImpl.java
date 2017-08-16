package controller;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;

import model.PlantingImpl;

/**
 * 
 * This class implements {@link PlantsToPickTodayTable} interface.
 *
 */
public class PlantsToPickTodayTableImpl implements PlantsToPickTodayTable {

    private final static int NUMCOL = 3;
    private final List<PlantingImpl> plantingList;
    private int select;

    /**
     * Builder for {@link PlantsToPickTodayTableImpl}.
     * 
     * @param plantingList
     *      {@link PlantingImpl}
     */
    public PlantsToPickTodayTableImpl(final List<PlantingImpl> plantingList) {
        this.plantingList = plantingList;
        final Object[][] plantingTable = new Object[plantingList.size()][NUMCOL];
        for (int i = 0; i < plantingList.size(); i++) {
            PlantingImpl p = plantingList.get(i);
            plantingTable[i][0] = p.getPlant().getName();
            plantingTable[i][1] = p.getPlant().getPosition();
            plantingTable[i][2] = p.getDates().
                    getSecond().
                    format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        }
    }

    @Override
    public void selectPlanting(final int pos) {
        this.select = pos;
    }

    @Override
    public void removePlating() {
        try {
        GreenhouseControllerImpl.getInstance()
            .removePlant(this.plantingList.get(select));
        } catch (NullPointerException e) { 
            System.out.println("Null Pointer Exception");
        }
    }

    /*
     * metodo da riguardare e finire
    @Override
    public void removeAllPlating() {
        for (Planting p : plantingList) {
            GreenhouseControllerImpl.getInstance()
                .removePlant(this.plantingList.
                        );
        }
    }
    */
}
