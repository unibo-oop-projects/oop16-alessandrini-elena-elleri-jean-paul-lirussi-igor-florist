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
import java.util.Collections;
import java.util.List;
import java.util.Optional;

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
    public void selectDates(final Date from, final Date to) {
        this.from = DateUtility.convert(from);
        this.to = DateUtility.convert(to);
    }

    @Override
    public void selectPlant(final int pos) {
        try {
            this.select = Optional.of(this.greenhouse.getGreenHouse().get(pos));
        } catch (final NullPointerException e) {
            System.out.println("Error in selectPlant");
        }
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
                //this.view.changeStatusColor(slots.indexOf(b), state);
                this.lastGreenhouseStatus.add(state);
            }
        } catch (final NullPointerException e) {
            System.out.println("Empty Greenhouse");
        }
    }

    @Override
    public void addAPlant(final PlantingImpl p) {
        if (this.isGreenhousefull()) {
            this.view.showError(this.view, "The Greenhouse is full of plant");
        } else {
            try {
                this.plantingM.addPlanting(p);
                System.out.println(this.plantingM.getAll().containsKey(p.getPlant()));
                System.out.println("1 - Debug string in GreenhouseControllerImpl - addPlanting");
                //store(this.plantingM);
                System.out.println("2 - Debug string in GreenhouseControllerImpl - addPlanting");
                int pos = minFreePosition(lastGreenhouseStatus);
                this.view.createPlantButton(p, pos);
                System.out.println("3 - Debug string in GreenhouseControllerImpl - addPlanting");
                this.update();
                System.out.println("4 - Debug string in GreenhouseControllerImpl - addPlanting");
                this.numPlantTot++;
                try {
                    this.lastGreenhouseStatus.set(pos, false);
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("IndexOutOfBoundException");
                }
                    System.out.println("5 - Debug string in GreenhouseControllerImpl - addPlanting");
                this.view.setPlantable(false);
            } /*catch (IOException e) {
                System.out.println("Debug string in GreenhouseControllerImpl - addPlanting");
                this.view.showError(this.view, "File planting.dat not found");
            } */catch (IllegalStateException e) {
                this.view.showError(this.view, "Illegal state exception");
            }
        }
    }

    @Override
    public void removePlant(final PlantingImpl p) {
        try {
            this.plantingM.removePlanting(p);
            store(this.plantingM);
            this.update();
            this.numPlantTot--;
            this.view.setPlantable(true);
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
    public boolean isGreenhousefull() {
        return this.numPlantTot == MAXNUMPLANT ? true : false;
    }

    @Override
    public GreenhouseView getGreenhouseView() {
        return this.view;
    }

    @Override
    public void clearAll() {
            final List<PlantingImpl> list = /*this.plantingM
                    .getAll()
                    .getOrDefault(this.select.get(), Collections.emptySet())
                    .stream()
                    .collect(toList());*/

                    this.plantingM.getSummaryToPickToday()
                    .getOrDefault(this.select.get(), Collections.emptySet())
                    .stream()
                    .collect(toList());

        for (PlantingImpl p : list) {
            this.plantingM.removePlanting(p);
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
    public PlantsToPickTodayTable getPlantsToPickToday() {
        return (new PlantsToPickTodayTableImpl(this.plantingM.getSummaryToPickToday()
                .getOrDefault(this.select.get(), Collections.emptySet())
                .stream()
                .collect(toList())));
    }

    /**
     * 
     * @param list
     * @return
     */
    private int minFreePosition (final List<Boolean> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i)) {
                return i;
            }
            if (i >= MAXNUMPLANT) {
                this.view.showError(this.view, "No empty space is left");
            }
        }
        return 0;
    }
}
