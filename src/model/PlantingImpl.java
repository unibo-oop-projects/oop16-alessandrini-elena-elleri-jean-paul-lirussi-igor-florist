package model;

import java.time.LocalDate;
import java.time.Period;

/**
 * the planting act.
 */
public class PlantingImpl implements Planting {

    private final Plant plant;
    private final Guest client;
    private final LocalDate start;
    private final LocalDate end;

    /**
     * @param plant the plant which is planted
     * @param client the client who buys the plant in the planting
     * @param start the start date of the planting
     * @param end the end date of the planting
     */
    public PlantingImpl(final Plant plant, final Guest client, final LocalDate start, final LocalDate end) {
        this.plant = plant;
        this.client = client;
        this.start = start;
        this.end = end;
    }

    @Override
    public Guest getGuest() {
        return this.client;
    }

    @Override
    public Pair<LocalDate, LocalDate> getDates() {
        return new Pair<LocalDate, LocalDate>(this.start, this.end);
    }

    @Override
    public Period getPeriod() {
        return Period.between(this.start, this.end);
    }

    @Override
    public Period getTime() {
        return Period.between(start, LocalDate.now());
    }

    @Override
    public Plant getPlant() {
        return this.plant;
    }

}
