package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *  the class which manages the plantings for every plant.
 */
public class PlantingManagerImpl implements PlantingManager {

    private final Map<PlantImpl, Set<PlantingImpl>> map;

    /**
     * initializing map.
     */
    public PlantingManagerImpl() {
        this.map = new HashMap<>(); //TODO why? hash?
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getAll() {
        return map;
    }

    @Override
    public boolean addPlanting(final PlantImpl plant, final PlantingImpl planting) {
        // TODO add planting with check
        return false;
    }

    @Override
    public boolean removePlanting(final PlantImpl plant, final PlantingImpl planting) {
        return this.map.get(plant).remove(planting);
    }

    @Override
    public boolean isPlantingAvaiable(final PlantingImpl plant, final LocalDate from, final LocalDate to) {
        // TODO check available
        return false;
    }

    @Override
    public boolean isPlantingAvaiablePeriod(final PlantingImpl plant, final LocalDate from, final Period period) {
        return this.isPlantingAvaiable(plant, from, from.plus(period));
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getSummaryToPickToday() {
        // TODO pick today
        return null;
    }

}
