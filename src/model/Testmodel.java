package model;

import java.time.LocalDate;
import java.time.Period;

/**
 * test class.
 *
 */
public final class Testmodel {


    private Testmodel() {
        //nocalled
    }

    /**
     * main of class.
     * @param args is unused
     */
    public static void main(final String[] args) {
    // TODO Auto-generated method stub

        final LocalDate data = LocalDate.of(2017, 05, 20);
        System.out.println("Data semina: " + data);

        final LocalDate now = LocalDate.now();
        final Period periodo = Period.between(data, now);
        System.out.println("giorni trascorsi: " + periodo.getDays());

    }

}
