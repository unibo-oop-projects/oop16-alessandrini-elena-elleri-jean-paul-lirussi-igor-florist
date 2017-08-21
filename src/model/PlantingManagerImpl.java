package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.common.base.FinalizablePhantomReference;

/**
 *  the class which manages the plantings for every plant.
 */
public class PlantingManagerImpl implements PlantingManager, Serializable {

    /**
     * UID generated.
     */
    private static final long serialVersionUID = -7483205960031563751L;
    private final Map<PlantImpl, Set<PlantingImpl>> map;

    /**
     * initializing map.
     */
    public PlantingManagerImpl() {
        this.map = new HashMap<>(); //XXX why? hash can be substituted? also in employeemanager
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getAll() {
        return map;
    }

    @Override
    public boolean addPlanting(final PlantImpl pos, final PlantingImpl planting) {
        if (map.containsKey(pos)) {
            this.map.get(pos).add(planting);
        } else {
            final Set<PlantingImpl> setperpianta = new HashSet<>();
            //isPlantingAvaiable(pos, planting.getDates().getFirst(), planting.getDates().getSecond());
            setperpianta.add(planting);
            this.map.put(pos, setperpianta);
        }
        return true;
    }

    @Override
    public boolean removePlanting(final PlantImpl pos, final PlantingImpl planting) {
        if (map.containsKey(pos)) {
            return this.map.get(pos).remove(planting);
        }
        throw new IllegalArgumentException("no plant find where remove the planting");
    }

    //TODO da scrivere meglio, questo non penso faccia il suo dovere, mettiamo solo piante oggi, non in futuro o nel passato
    //quindi basta controllare se oggi quel posto Ë libero, senza pos si fa fatica a fare anche questo
    //con pos Ë un attimo
    @Override
    public boolean isPlantingAvaiable(final PlantImpl plant, final LocalDate from, final LocalDate to) {
        final Iterator<PlantingImpl> iterator = map.get(plant).iterator();
        while (iterator.hasNext()) {
            final PlantingImpl planting = iterator.next();
            //qui c√® la planting che itera della pianta data
            //se si interseca
            if (!(planting.getDates().getFirst().isAfter(to) || planting.getDates().getSecond().isBefore(from))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isPlantingAvaiablePeriod(final PlantImpl plant, final LocalDate from, final Period period) {
        return this.isPlantingAvaiable(plant, from, from.plus(period));
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getSummaryToPickToday() {
        // XXX pick today review, lambda?
        //new map, search every plant if in the set a planting ends today
        final Map<PlantImpl, Set<PlantingImpl>> picktoday = new HashMap<>();
        //ciclo le chiavi
        for (final PlantImpl key : map.keySet()) {
            final Set<PlantingImpl> setpianta = map.get(key);
            //devo iterare il set alla ricerca di una piantata che termina oggi
            //potevo utilizzare anche un while creando l'iteratore prima
            for (final Iterator<PlantingImpl> iteratore = setpianta.iterator(); iteratore.hasNext();) {
                final PlantingImpl planting = iteratore.next();
                if (planting.getDates().getSecond() == LocalDate.now()) {
                    picktoday.put(key, setpianta);
                }
            }
        }
        return picktoday;
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getSummaryToPickDate(final LocalDate date) {
        //new map, search every plant if in the set a planting ends the date
        final Map<PlantImpl, Set<PlantingImpl>> picktoday = new HashMap<>();
        //ciclo le chiavi
        for (final PlantImpl key : map.keySet()) {
            final Set<PlantingImpl> setpianta = map.get(key);
            //devo iterare il set alla ricerca di una piantata che termina il giorno passato
            //potevo utilizzare anche un while creando l'iteratore prima
            for (final Iterator<PlantingImpl> iteratore = setpianta.iterator(); iteratore.hasNext();) {
                final PlantingImpl planting = iteratore.next();
                if (planting.getDates().getSecond() == date) {
                    picktoday.put(key, setpianta);
                }
            }
        }
        return picktoday;
    }

    @Override
    public int getNumFlowersinthemap() {
        return map.size();
    }

    @Override
    public boolean isMapEmpty() {
        return map.isEmpty();
    }
}
