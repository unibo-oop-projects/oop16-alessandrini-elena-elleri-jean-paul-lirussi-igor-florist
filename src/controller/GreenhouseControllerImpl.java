package controller;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import java.sql.Date;
import java.text.DateFormatSymbols;
import java.time.LocalDate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TooManyListenersException;
import java.util.Optional;
import java.util.Set;

import model.Greenhouse;
import model.GreenhouseImp;
import model.Plant;
import model.Planting;
import model.PlantingManager;
import model.Pair;

import view.GreenhouseView;

/**
 * This class implements {@link GreenhouseController}.
 *
 */
public final class GreenhouseControllerImpl implements GreenhouseController {

    private static final int MAXNUMPLANT = 40;
    private static final String PATH_TO_FILE = System.getProperty("user.home")
            + System.getProperty("file.separator")
            + ".thebloomingflorist"
            + System.getProperty("file.separator")
            + "planting.dat";
    private static final GreenhouseController SINGLETON = new GreenhouseControllerImpl();

    private GreenhouseView view;
    private final PlantingManager plantingM;
    private Greenhouse greenhouse;
    private final Optional<Plant> select;
    private LocalDate from;
    private LocalDate to;
    private final List<Boolean> lastGreenhouseStatus;

    /**
     * 
     */
    private GreenhouseControllerImpl() {
        PlantingManager mod;
        try {
            mod = load();
            System.out.println("planting.dat was loaded");
        } catch (final IOException | ClassNotFoundException e) {
            System.out.println("planting.dat can't be loaded");
        }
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
                new BufferedInputStream(new FileInputStream(PATH_TO_FILE)))) {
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
                new BufferedOutputStream(new FileOutputStream(PATH_TO_FILE)))) {
            out.writeObject(toWrite);
        }
    }

/********************************************************************************************/

    @Override
    public List<Plant> getAllPlant() {
        return this.greenhouse.getGreenhouse().stream().collect(toList());
    }

    @Override
    public void selectDates(final Date from, final Date to) {
        this.from = DateUtility.convert(from);
        this.to = DateUtility.convert(to);
    }

    //può essere fatto diversamente? ha senso?
    //
    @Override
    public void selectPlant(final int pos) {
        this.select = Optional.of(this.greenhouse.getGreenhouse().get(pos));
        if (this.lastGreenhouseStatus.get(pos)) {
            this.view.setPlantable(true);
        } else {
            this.view.setPlantable(false);
        }
    }

    // non voglio far vedere tutti i posti compresi quelli liberi
    // ma solo quelli in cui c'è una pianta (una Planting)
    // questo metodo serve solo per aggiornare, la view
    // deve gestire i posti vuoi e non farli vedere
    @Override
    public void update() {
        this.lastGreenhouseStatus.clear();
        final List<Plant> slots = this.greenhouse.getGreenhouse();
        for (Plant b : slots) {
            final boolean state = this.plantingM.isFree(b, this.from, this.to);
            this.view.changeStatusColor(slots.indexOf(b), state);
            this.lastGreenhouseStatus.add(state);
        }
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    @Override
    public void addAPlant(final Planting p) {
        try {
            this.plantingM.addPlanting(select.get(), p);
            store(this.plantingM);
            this.update();
            this.view.showMessage("Plant added succesfully", this.view);
            this.view.setPlantable(false);
        } catch (IOException e) {
            this.view.showError("File planting.dat not found", this.view);
        } catch (IllegalStateException e) {
            this.view.showError("Illegal state exception", this.view);
        }
    }

    @Override
    public void removePlant(final Planting p) {
        try {
            this.plantingM.removePlanting(select.get(), p);
            store(this.plantingM);
            this.update();
            this.view.showMessage("Plant removed succesfully", this.view);
            this.view.setPlantable(true);
        } catch (IOException e) {
            this.view.showError("File planting.dat not found", this.view);
        } catch (IllegalStateException e) {
            this.view.showError("Illegal state exception", this.view);
        }
    }

    /**
     * This method shows a message if nothing has been selected.
     * 
     */
    private void checkIfSelection() {
        try {
            this.select.orElseThrow(IllegalStateException::new);
        } catch (IllegalStateException e) {
            this.view.showMessage("Nothing selected", this.view);
        }
    }

    @Override
    public void tryToPlant() {
        this.checkIfSelection();
        this.select.ifPresent(p -> new PlantingManagerController(from, to, p));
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
    public void plantsToPickToday() {
        this.checkIfSelection();
        if (this.select.isPresent()) {
            new PlantsToPickTodayTable(this.plantingM.getSummaryToPickToday()
                    .getOrDefault(this.select.get(), Collections.emptySet())
                    .stream()
                    .collect(toList()));
            //TODO aggiungi il controllo su oggi nel model
            //ci vorrebbe un metodo getSummaryToPickToday()
            //che restituisce ua lista di Planting da pick oggi
            //TODO aggiungi anche metodo update in table 
        }
    }

    @Override
    public void clearAll() {
        final List<Planting> list = new ArrayList<>(this.plantingM
                .getSummary()
                .getOrDefault(this.select.get(),Collections.emptySet()
                .stream()
                .collect(toList()));
        
        for (Planting p : list) {
            this.plantingM.removePlanting(p);
        }

        try {
            store(this.plantingM);
            this.update();
            this.view.showMessage("Plants removed succesfully", this.view);
            this.view.setPlantable(false);
        } catch (IOException e) {
            this.view.showError("File planting.dat not found", this.view);
        } catch (IllegalStateException e) {
            this.view.showError("Illegal state exception", this.view);
        }
    }
  
    @Override
    public List<String> getAllPlantAsString() {
        final List<Planting> list = new ArrayList<>(this.plantingM
                .getSummary()
                .getOrDefault(this.select.get(),Collections.emptySet()
                .stream()
                .collect(toList()));
        
        final List<String> out = new ArrayList<>();
        final Plant plant;
        final Pair<LocalDate,LocalDate> dates;

        for (Planting e : list) {
            plant = e.getPlant();
            from = dates.getLeft();
            to = dates.getRight();
            out.add("" + plant.getName() + ", planted: " + from 
                    + ", to pick: " + to);
        }
        for (int i = out.size(); i <= MAXNUMPLANT; i++) {
            out.add("Empty space ");
        }
        return out;
    }

    @Override
    public GreenhouseView getGreenhouseView() {
        return this.view;
    }

    @Override
    public PlantingManager getPlantingManager() {
        return this.plantingM;
    }
}
