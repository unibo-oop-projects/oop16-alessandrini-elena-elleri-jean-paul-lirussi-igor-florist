package controller;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;

/**
 * 
 * This class implements {@link PlantsToPickTodayTable} interface.
 *
 */
public class PlantsToPickTodayTableImpl implements PlantsToPickTodayTable {

    private final static int NUMCOL = 3;
    private final List<Planting> plantingList;
    private int select;

    /**
     * Builder for {@link PlantsToPickTodayTableImpl}.
     * 
     */
    public public PlantsToPickTodayTableImpl(final List<Planting> plantingList) {
        this.plantingList = plantingList;
        final Object[][] plantingTable = new Object[plantingList.size()][NUMCOL];
        for (int i = 0; i < plantingList.size(); i++) {
            Planting p = plantingList.get(i);
            plantingTable[i][0] = p.getPlant().getName();
            plantingTable[i][1] = p.getPlant().getPosition();
            plantingTable[i][2] = p.getDates().
                    getY().
                    format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        }
    }

    @Override
    public void selectPlanting(final int pos) {
        this.select = pos;
    }

    @Override
    public void removePlating() {
        GreenhouseControllerImpl.getInstance()
            .removePlant(this.plantingList.get(select));
    }

    /*
     * metodo da riguardare e finire quando viene pushata Planting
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
