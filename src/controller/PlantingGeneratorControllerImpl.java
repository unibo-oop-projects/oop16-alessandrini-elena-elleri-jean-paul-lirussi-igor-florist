package controller;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.List;
import java.util.Optional;

import model.Employee;
import model.Plant;
import view.PlantingGeneratorView;
import model.PlantImpl;
import model.Planting;
import model.PlantingImpl;
import model.Rose;

/**
 * This class implements {@link PlantingGeneratorController}.
 *
 */
public class PlantingGeneratorControllerImpl implements PlantingGeneratorController {

    private final PlantingGeneratorView view;

    private final PlantImpl plantPosition;
    private PlantImpl selectedPlant;

    private final List<Employee> empl;
    private Optional<Employee> selectedEmployee;

    private PlantingImpl planting;
    private LocalDate from;
    private LocalDate to;

    /**
     * A simple builder for {@link PlantingGeneratorControllerImpl}.
     * 
     * @param from
     *            {@link LocalDate}
     * @param to
     *            {@link LocalDate}
     * @param p
     *            {@link Plant} to plant.
     */
    public PlantingGeneratorControllerImpl(final LocalDate from, final LocalDate to, final PlantImpl p) {
        this.from = from;
        this.to = to;
        this.plantPosition = p;
        this.selectedEmployee = Optional.empty();
        this.empl = EmployeeControllerImpl.getInstance().getAllEmployee();
        Object[][] table = EmployeeControllerImpl.getInstance().getEmployeeTable();
        final String stringFrom = this.from.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        final String stringTo = this.from.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));

        // make all that i do effectives on {@link PlantingGeneratorView}
        this.view = new PlantingGeneratorView(table);
        this.view.setController(this);
        this.view.init();
    }

    @Override
    public void updatePlant(final PlantImpl pl) {
        this.selectedPlant = this.plantPosition;
        this.updatePlanting();
    }

    @Override
    public void updatePlanting() {
        final Employee empl = this.selectedEmployee.orElse(null);
        PlantingImpl pl = new PlantingImpl(this.selectedPlant, empl, this.from, this.to);
        this.planting = pl;
    }

    @Override
    public void updateDates(final LocalDate from, final LocalDate to) {
        this.from = from;
        this.to = to;
        this.updatePlanting();
    }

    @Override
    public void updateEmployee(final int pos) {
        this.selectedEmployee = Optional.of(this.empl.get(pos));
        this.updatePlanting();
    }

    @Override
    public void confirm() {
        GreenhouseControllerImpl.getInstance().addAPlant(this.planting);
        this.view.close();
    }
}
