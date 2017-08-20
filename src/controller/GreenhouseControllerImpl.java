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

import model.Employee;
import model.Greenhouse;
import model.Plant;
import model.PlantImpl;
import model.Planting;
import model.PlantingImpl;
import model.PlantingManager;
import model.PlantingManagerImpl;
import model.Rose;
import view.GreenhouseView;
import view.GreenhouseViewImpl;
import static java.util.stream.Collectors.*;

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

    /*
    static {
        PlantingManagerImpl toWrite = new PlantingManagerImpl();
        Rose rose1 = new Rose();
        Employee empl1 = new Employee("Pippo", "Pluto", "ASDFGH56JKLEUR7T", "qui", "quo", "336545874", "qua@gmail.com");
        PlantingImpl planting1 = new PlantingImpl(rose1, empl1, LocalDate.now(), LocalDate.now());

        toWrite.addPlanting(rose1, planting1);
        try {
            store(toWrite);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
*/

    private static final GreenhouseController SINGLETON = new GreenhouseControllerImpl();

    private GreenhouseViewImpl view;
    private final PlantingManagerImpl plantingM;
    private Greenhouse greenhouse;
    private Optional<PlantImpl> select;
    private LocalDate from;
    private LocalDate to;
    private final List<Boolean> lastGreenhouseStatus;

    /**
     * Builder without parameters.
     * 
     */
    public GreenhouseControllerImpl() {
        PlantingManagerImpl model = null;
        try {
            model = load();
            //da errore solo la prima volta
            System.out.println("planting.dat was loaded");
        } catch (final IOException | ClassNotFoundException e) {
            System.out.println("planting.dat can't be loaded");
        }
        this.view = new GreenhouseViewImpl(this);
        this.plantingM = Optional.ofNullable(model).orElse(new PlantingManagerImpl());
        this.lastGreenhouseStatus = new ArrayList<>();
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

    private static PlantingManagerImpl load() throws IOException, ClassNotFoundException {
        try (ObjectInputStream input = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream(PATH)))) {
            return (PlantingManagerImpl) input.readObject();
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
            out.writeObject(toWrite);
        }
    }

/********************************************************************************************/

    @Override
    public List<PlantImpl> getAllPlant() {
        try {
        return this.greenhouse.getGreenHouse().stream().collect(toList());
        } catch (final NullPointerException e) {
            System.out.println("Error in getAllPlant");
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
        this.lastGreenhouseStatus.clear();
        try {
            List<PlantImpl> slots = this.greenhouse.getGreenHouse();
            for (PlantImpl b : slots) {
                final boolean state = this.plantingM.isPlantingAvaiable(b, this.from, this.to);
                this.view.changeStatusColor(slots.indexOf(b), state);
                this.lastGreenhouseStatus.add(state);
            }
        } catch (final NullPointerException e) {
            System.out.println("Empty Greenhouse");
        }
    }

    @Override
    public void tryToPlant() {
        this.checkIfSelection();
        this.select.ifPresent(p -> 
                    new PlantingGeneratorControllerImpl(from, to, p));
    }

    @Override
    public void addAPlant(final PlantingImpl p) {
        try {
            this.plantingM.addPlanting(select.get(), p);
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
    public void removePlant(final PlantingImpl p) {
        try {
            this.plantingM.removePlanting(p);
            store(this.plantingM);
            this.update();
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
            from = dates.getX();
            to = dates.getY();
            out.add("" + plant.getName() + ", planted: " + from 
                    + ", to pick: " + to);
        }
        for (int i = out.size(); i <= MAXNUMPLANT; i++) {
            out.add("Empty space ");
        }
        return out;
    }

    /**
     * This method shows a message if nothing has been selected.
     * 
     */
    private void checkIfSelection() {
        try {
            this.select.orElseThrow(IllegalStateException::new);
        } catch (IllegalStateException e) {
            this.view.showMessage(this.view, "Nothing selected");
        }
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
}
