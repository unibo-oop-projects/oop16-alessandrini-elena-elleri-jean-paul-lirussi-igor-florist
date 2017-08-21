package controller;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.List;

import org.omg.CORBA.PUBLIC_MEMBER;

import model.PlantingImpl;

/**
 * 
 * This class implements {@link PlantsToPickTodayTable} interface.
 *
 */
public class PlantsToPickTodayTableImpl implements PlantsToPickTodayTable {

    private final int numCol = 3;
    private final List<PlantingImpl> plantingList;
    private int select;
    private final Object[][] plantingTable;

    /**
     * Builder for {@link PlantsToPickTodayTableImpl}.
     * 
     * @param plantingList
     *      {@link PlantingImpl}
     */
    public PlantsToPickTodayTableImpl(final List<PlantingImpl> plantingList) {
        this.plantingList = plantingList;

        plantingTable = new Object[plantingList.size()][numCol];
        for (int i = 0; i < plantingList.size(); i++) {
            PlantingImpl p = plantingList.get(i);
            plantingTable[i][0] = p.getPlant().getName();
            //TODO bisogna riguardarci aggiungendo getPos() in PlantImpl
            plantingTable[i][1] = p.getDates().
                    getSecond().
                    format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        }

        List<String> list = new ArrayList<>();
        for (PlantingImpl p : this.plantingList) {
            list.add("Plant type: " 
                    + p.getPlant().getName() 
                    + " To Pick Date: " 
                    + p.getDates().getSecond().
                        format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT)));
        }
    }

    @Override
    public void selectPlanting(final int pos) {
        this.select = pos;
        //TODO setRemoveEnable(true);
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
    
    @Override
    public Object[][] getToPickTable() {
        return this.plantingTable;
    }
}
