package controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import model.Greenhouse;
import model.Pair;
import model.Plant;
import model.PlantImpl;
import model.PlantingImpl;
import model.PlantingManager;
import model.PlantingManagerImpl;
import view.GreenhouseView;
import view.GreenhouseViewImpl;
import static java.util.stream.Collectors.toList;

/**
 * This class implements {@link GreenhouseController}.
 *
 */
public final class GreenhouseControllerImpl implements GreenhouseController {

    private static final int MAXNUMPLANT = 40;
    private static final String PATH = System.getProperty("user.home")
            + System.getProperty("file.separator")
            + ".thebloomingflorist"
            + System.getProperty("file.separator")
            + "planting.dat";

    private static final GreenhouseController SINGLETON = new GreenhouseControllerImpl();

    private int numPlantTot = 0;
    private GreenhouseViewImpl view;
    private final PlantingManager plantingM;
    private Greenhouse greenhouse;
    private Optional<PlantImpl> select;
    private LocalDate from;
    private LocalDate to;
    private List<Boolean> lastGreenhouseStatus;

    /**
     * Builder without parameters.
     * 
     */
    public GreenhouseControllerImpl() {
        PlantingManager model = null;
        try {
            model = load();
            System.out.println("planting.dat was loaded");
        } catch (final IOException | ClassNotFoundException e) {
            System.out.println("planting.dat can't be loaded");
        }
        this.view = new GreenhouseViewImpl(this);
        this.plantingM = Optional.ofNullable(model).orElse(new PlantingManagerImpl());
        this.lastGreenhouseStatus = new ArrayList<>(MAXNUMPLANT);
        for (int i = 0; i < this.lastGreenhouseStatus.size(); i++) {
            this.lastGreenhouseStatus.set(i, true);
        }
        this.select = Optional.empty();
        this.update();
    }

    /**
     * This method load planting.dat
     * 
     * @return {@link PlantingManager}
     * @throws IOException,
     *             ClassNotFoundException
     */
    private static PlantingManager load() throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(PATH)));) {
            return (PlantingManager) input.readObject();
        }
    }

    /**
     * This method store the {@link PlantingManager} passed on planting.dat file
     * 
     * @param toWrite
     *            {@link PlantingManager} stored
     * @throws IOException
     */
    private static void store(final PlantingManager toWrite) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new BufferedOutputStream(new FileOutputStream(PATH)))) {
            System.out.println("Debug string in store() " + toWrite);
            out.writeObject(toWrite);
        }
    }

    /**
     * 
     * 
     */
    public void openPlantingGenerator() {
        int posFree;
        try {
        posFree = this.greenhouse.minPosFree();
        } catch (NullPointerException e) {
            posFree = 0;
        }
        new PlantingGeneratorControllerImpl(posFree);
    }

    @Override
    public List<PlantImpl> getAllPlant() {
        if (!this.greenhouse.isEmpty()) {
            try {
                return this.greenhouse.getGreenHouse().stream().collect(toList());
            } catch (final NullPointerException e) {
                System.out.println("Error in getAllPlant");
            }
        }
        return null;
    }

    @Override
    public void selectDate(final Date date) {
        this.from = LocalDate.now();
        this.to = DateUtility.convert(date);
    }

    @Override
    public void selectPlant(final int pos) {
        this.select = Optional.of(this.greenhouse.getGreenHouse().get(pos));
        if (this.lastGreenhouseStatus.get(pos)) {
            this.view.setPlantable(true);
        } else {
            this.view.setPlantable(false);
        }
    }

    @Override
    public void update() {
        this.lastGreenhouseStatus = new ArrayList<>(MAXNUMPLANT); 
        try {
            List<PlantImpl> slots = this.greenhouse.getGreenHouse();
            for (PlantImpl b : slots) {
                final boolean state = this.plantingM.isPlantingAvaiable(b, LocalDate.now(), LocalDate.now());
                System.out.println(state);
                this.lastGreenhouseStatus.add(state);
            }
        } catch (final NullPointerException e) {
            System.out.println("Empty Greenhouse");
        }
    }

    /**
     * This method shows an error if nothing is selected.
     * 
     */

    @Override
    public void addAPlant(final PlantingImpl p) {
        if (this.isGreenhouseFull()) {
            this.view.showError(this.view, "The Greenhouse is full of plant");
        } else {
            try {
                try {
                    this.plantingM.addPlanting(this.select.get(), p);
                } catch (NoSuchElementException e) {

                }
                //System.out.println(this.plantingM.getAll().containsKey(p.getPlant()));
                //System.out.println("1 - Debug string in GreenhouseControllerImpl - addPlanting");
                store(this.plantingM);
                //System.out.println("2 - Debug string in GreenhouseControllerImpl - addPlanting");
                this.update();
                this.view.createPlantButton(p, numPlantTot);
                //System.out.println("3 - Debug string in GreenhouseControllerImpl - addPlanting");
                //System.out.println("4 - Debug string in GreenhouseControllerImpl - addPlanting");
                this.numPlantTot++;
                //System.out.println("5 - Debug string in GreenhouseControllerImpl - addPlanting");
            } catch (IOException e) {
                System.out.println("Debug string in GreenhouseControllerImpl - addPlanting");
                this.view.showError(this.view, "File planting.dat not found");
            } catch (IllegalStateException e) {
                this.view.showError(this.view, "Illegal state exception");
            }
        }
    }

    @Override
    public void removePlant(final PlantingImpl p) {
        try {
            this.plantingM.removePlanting(this.select.get(), p);
            store(this.plantingM);
            this.update();
            this.numPlantTot--;
            //this.removePlantButton(pos);
        } catch (IOException e) {
            this.view.showError(this.view, "File planting.dat not found");
        } catch (IllegalStateException e) {
            this.view.showError(this.view, "Illegal state exception");
        }
    }

    @SuppressWarnings("null")
    @Override
    public List<String> getAllPlantAsString() {
        final List<PlantingImpl> list = this.plantingM
                .getAll()
                .getOrDefault(this.select.get(), Collections.emptySet())
                .stream()
                .collect(toList());

        List<String> out = new ArrayList<>();
        Plant plant;
        Pair<LocalDate, LocalDate> dates = null;

        for (PlantingImpl e : list) {
            plant = e.getPlant();
            from = dates.getFirst();
            to = dates.getSecond();
            out.add("" + plant.getName() + ", planted: " + from 
                    + ", to pick: " + to);
        }
        for (int i = out.size(); i <= MAXNUMPLANT; i++) {
            out.add("Empty space ");
        }
        return out;
    }

    /**
     * This method return SINGLETON.
     * 
     * @return SINGLETON
     */
    public static GreenhouseController getInstance() {
        return SINGLETON;
    }

    @Override
    public boolean isGreenhouseFull() {
        return this.numPlantTot == MAXNUMPLANT ? true : false;
    }

    @Override
    public GreenhouseView getGreenhouseView() {
        return this.view;
    }

    @Override
    public void clearAll() {
            final List<PlantingImpl> list = 
                    this.plantingM.getSummaryToPickToday()
                    .getOrDefault(this.select.get(), Collections.emptySet())
                    .stream()
                    .collect(toList());

        for (PlantingImpl p : list) {
            this.plantingM.removePlanting((PlantImpl) p.getPlant(), p);
        }

        try {
            store(this.plantingM);
            this.update();
            this.view.setPlantable(false);
        } catch (IOException e) {
            this.view.showError(this.view, "File planting.dat not found");
        } catch (IllegalStateException e) {
            this.view.showError(this.view, "Illegal state exception");
        }
    }

    @Override
    public PlantingManager getPlantingManager() {
        return this.plantingM;
    }

    @Override
    public void getPlantsToPickToday() {
        //new PlantsToPickTodayTableImpl(this.plantingM.getSummaryToPickToday().values().stream().flatMap(Set :: stream).collect(toList()));
        //.map(p->p.getValue()).collect(Collectors.toList()
        //Map<PlantImpl, Set<PlantingImpl>> map = this.plantingM.getSummaryToPickToday();
        //List<PlantingImpl> list = null;
        //map.values().forEach(p->list.add((PlantingImpl) p.stream()));


        //new PlantsToPickTodayTableImpl(list);

    }

    /**
     * 
     * @param date
     * @return
     */
    public void getPlantsToPickInDate(LocalDate date) {
        System.out.println(this.plantingM.toString() + "BBBBBBBBBBBBBBBBBB");
        System.out.println(this.greenhouse.getGreenHouse().toString() + "CCCCCCCCCCCCCCCCCCC");
        List<PlantingImpl> list = this.plantingM.getSummaryToPickDate(date);
        new PlantsToPickTodayTableImpl(list);

    }
}
