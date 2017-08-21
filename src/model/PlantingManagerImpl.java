package model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;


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
        this.map = new HashMap<>();
    }

    @Override
    public Map<PlantImpl, Set<PlantingImpl>> getAll() {
        return map;
    }

    @Override
    public boolean addPlanting(final PlantImpl plant, final PlantingImpl planting) {
        if (map.containsKey(plant)) { //se la mappa contiene la pianta
            if (isPlantingAvaiable(plant, planting.getDates().getFirst(), planting.getDates().getSecond())) {
                //se si può piantare
                this.map.get(plant).add(planting);
            } else {
                throw new IllegalArgumentException("no planting available.");
            }
        } else {    //se la mappa non contiene la pianta
            final Set<PlantingImpl> setperpianta = new HashSet<>(); //nuovo set
            setperpianta.add(planting); //ci aggiungo la piantata
            this.map.put(plant, setperpianta);  //metto la nuova pianta con il set nella mappa
        }
        return true;
    }

    @Override
    public boolean removePlanting(final PlantImpl plant, final PlantingImpl planting) {
        if (map.containsKey(plant)) {
            return this.map.get(plant).remove(planting);
        }
        throw new IllegalArgumentException("no plant find where remove the planting");
    }

    //la chiave rimane la stessa nella mappa quindi funziona
    @Override
    public boolean isPlantingAvaiable(final PlantImpl plant, final LocalDate from, final LocalDate to) {
        final Iterator<PlantingImpl> iterator = map.get(plant).iterator();
        while (iterator.hasNext()) {
            final PlantingImpl planting = iterator.next();
            //qui cè la planting che itera della pianta data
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
    public List<PlantingImpl> getSummaryToPickDate(final LocalDate date) {
        //new map, search every plant if in the set a planting ends the date
        final List<PlantingImpl> pickdate = new LinkedList<>();
        //ciclo le chiavi
        for (final PlantImpl key : map.keySet()) {
            for (final PlantingImpl planting : map.get(key)) {
                if (planting.getDates().getSecond() == date) {
                    pickdate.add(planting);
                }
            }
            /*final Set<PlantingImpl> setpianta = map.get(key);
            //devo iterare il set alla ricerca di una piantata che termina il giorno passato
            //potevo utilizzare anche un while creando l'iteratore prima
            for (final Iterator<PlantingImpl> iteratore = setpianta.iterator(); iteratore.hasNext();) {
                final PlantingImpl planting = iteratore.next();
                if (planting.getDates().getSecond() == date) {
                    picktoday.put(key, setpianta);
                }
            }*/
        }
<<<<<<< HEAD
        System.out.println(picktoday.toString() + "AAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        return picktoday;
=======
        if (pickdate.isEmpty()) {
            throw new IllegalArgumentException("no plantings to pick in this date!");
        }
        return pickdate;
>>>>>>> 259262297f99529d9ab37eda5c95fbddedbe10bb
    }

    @Override
    public int getNumFlowersinthemap() {
        return map.size();
    }

    @Override
    public boolean isMapEmpty() {
        return map.isEmpty();
    }

    @Override
    public List<PlantImpl> getPlantsInMap() {
        final List<PlantImpl> listapiante = new LinkedList<>();
        for (final PlantImpl key : map.keySet()) {
            listapiante.add(key);
        }
        return listapiante;
    }
}
