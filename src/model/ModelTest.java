package model;

import static org.junit.Assert.fail;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertNotNull;


import org.junit.Test;

import model.Employee.Duty;

import java.io.File;
import java.time.LocalDate;
import java.time.Period;


/**
 * class for model test v15.
 */
public class ModelTest {

    private static final int INTERO = 5; //meglio non superi i 27 (aumenterebbe il mese e non i giorni)
    private static final int INTERO2 = 9; //4 in più di intero

    private static final int ANNO = 1990; //meglio non superi i 27 (aumenterebbe il mese e non i giorni)
    private static final int ANNO2 = 1985;
    /**
     * Test 1.
     * test periodi trascorsi e colori
     */
    @Test
    public void test() {
        //test funzionamento date
        final LocalDate primasemina = LocalDate.of(2017, 05, 20);
        System.out.println("Data semina: " + primasemina);

        final LocalDate now = LocalDate.now();
        System.out.println("Data oggi: " + now);

        //test periodo
        Period periodo = Period.between(primasemina, now);
        System.out.println("tempo trascorso: " + periodo.getMonths() + " mesi e " + periodo.getDays() + " giorni");
        assertEquals(periodo, primasemina.until(now));
        //stampa colori
        for (final Color c: Color.values()) {
            System.out.print(c + " ");
        }
        periodo = periodo.normalized();
        //periodo = periodo.negated();
        if (periodo.isNegative()) {
            fail("negative period");
        }
    }



    /**
     * Test 2.
     * test aggiunta e sottrazione giorni a periodi.
     */
    @Test
    public void test2() {
        //somma
        Period periodo2 = Period.ofDays(2);
        periodo2 = periodo2.plusDays(2);
        assertEquals(periodo2.plusDays(INTERO).getDays(), INTERO2);
        //sottrazione
        Period periodo3 = Period.ofDays(8);
        periodo3 = periodo3.minusDays(4);
        assertEquals(periodo3.getDays(), INTERO2 - INTERO);
    }

    /**
     * Test 3.
     * controllo proprietà tipi di fiori.
     */
    @Test
    public void test3() {
        final Rose r1 = new Rose();
        final Narcissus n1 = new Narcissus();
        final Carnation g1 = new Carnation();
        //controllo colori
        assertEquals(r1.getColor(), Color.RED); //rosa rossa
        assertEquals(n1.getColor(), Color.YELLOW); //narciso giallo
        //controllo condizione
        n1.setCondition(Condition.BUD);
        assertEquals(n1.getCondition(), Condition.BUD);
        //controllo acqua 
        n1.setWatered(true);
        n1.setDate(LocalDate.now().minusDays(INTERO)); //semina 5 giorni fa
        assertTrue(n1.isWatered());
        n1.setWatered(false);
        assertFalse(n1.isWatered());
        //controllo data semina e età
        assertEquals(n1.getDate(), LocalDate.now().minusDays(INTERO));
        assertEquals(n1.getAge().getDays(), INTERO);
        //stampe narciso
        System.out.println("\nNarciso: cond-water-color : " + n1.getCondition() + n1.isWatered() + n1.getColor());
        System.out.println("Narciso->semina 5 giorni fa: " + n1.getDate() + " giorni dalla semina: " + n1.getAge().getDays());
        System.out.println(("file separator: " + File.separator + " file-esempio.txt"));
        System.out.println(g1.getDescription());
    }

    /**
     * Test 4.
     * controllo persone dipendenti e guest.
     */
    @Test
    public void test4() {
        //final Narciso n1 = new Narciso();
        //stampe narciso
        //assertNotNull(n1.getDescription());
        final Employee emp1 = new Employee("gigi", "chino", "GGFCC45", "Padova", "via call", INTERO, "gigi@gmial.ccc");
        emp1.setEmpCode(ANNO);
        emp1.setDuty(Duty.SELLER);
        final Employee emp2 = emp1;
        assertEquals(emp1, emp2);
        emp2.setEmpCode(ANNO2);
        assertEquals(emp1.getFc(), emp2.getFc());

        //stampe 
        System.out.println("\n Codice primo imp: " + emp1.getEmpCode());
        System.out.println(" Impiego primo imp: " + emp1.getDuty());
        System.out.println(" Codice secondo imp: " + emp2.getEmpCode());
    }

    /**
     * Test 5.
     * controllo builder per le perone clienti e impiegati.
     */
    @Test
    public void test5() {
        //con builder
        //cast necessary
        final Guest guest1 = (Guest) new GuestBuilder().name("marco")
                                        .surname("rossi")
                                        .cf("MP993")
                                        .build();

        final Employee employee1 = new EmployeeBuilder().name("maria")
                                                            .surname("rossi")
                                                            .cf("MR234")
                                                            .build();
        assertEquals(guest1.getSurname(), employee1.getSurname());
        //Stamp
        System.out.println("\n nome primo guest: " + guest1.getName());
        System.out.println(" Fisc code primo guest: " + guest1.getFc());
        System.out.println(" Nome primo imp: " + employee1.getName());
        System.out.println(" Età primo imp: " + employee1.getAge());

        employee1.setDuty(Duty.MANAGER);
        employee1.setEmpCode(0);

        final Employee employee2 = new EmployeeBuilder().name("franca")
                .surname("coni")
                .cf("FRC34")
                .build();

        employee2.setEmpCode(INTERO2);
        employee2.setDuty(Duty.MANAGER);

        assertEquals(employee1.getDuty(), employee2.getDuty());
        assertEquals(employee1.getSurname(), guest1.getSurname());

        //Stamp
        System.out.println("\n mansione primo imp: " + employee1.getDuty());
        System.out.println(" mansione secondo imp: " + employee2.getDuty());
        System.out.println(" codice primo imp: " + employee1.getEmpCode());
        System.out.println(" codice secondo imp: " + employee2.getEmpCode());
    }

    /**
     * Test 6.
     * GreenHouse.
     * test aggiunta e sottrazione fiori a Greenhouse.
     * metodi getter e setter
     */
    @Test
    public void test6() {
        final GreenhouseImpl greenH = new GreenhouseImpl();
        greenH.setDaisyNum(INTERO);
        greenH.setRoseNum(INTERO2);
        greenH.setTulipNum(INTERO);
        assertEquals(greenH.getTulipNum(), greenH.getDaisyNum());
        assertEquals(greenH.getDaisyNum() - greenH.getRoseNum(), INTERO - INTERO2);

        System.out.println("\n  green house daisy flowers : " + greenH.getDaisyNum());
        System.out.println(" green house rose flowers : " + greenH.getRoseNum());
        System.out.println(" green house Tulip flowers : " + greenH.getTulipNum());
        System.out.println(" green house generic flowers : " + greenH.getGenericPTNum());

        System.out.println("\ngreen house flowers : " + greenH.getNumFlowers());
        System.out.println("green house free spaces : " + greenH.getNumFreeSpaces());

        greenH.setAllFlowerNum(INTERO, INTERO, INTERO2, INTERO2, INTERO2);

        System.out.println("\n >green house flowers : " + greenH.getDaisyNum() + " " + greenH.getGenericPTNum() + " " + greenH.getLilyNum() + " "
                                                        + greenH.getRoseNum() + " " + greenH.getTulipNum());

        System.out.println("\ngreen house flowers : " + greenH.getNumFlowers());
        System.out.println("green house free spaces : " + greenH.getNumFreeSpaces());

        assertEquals(greenH.getDaisyNum(), greenH.getGenericPTNum());
        assertEquals(greenH.getRoseNum(), greenH.getTulipNum());
        assertEquals(greenH.getLilyNum(), INTERO2);
    }

    /**
     * Test 7.
     * Planting.
     * creazione piantata: Planting
     * ottenimento pianta cliente e date della planting
     */
    @Test
    public void test7() {
        //nuova pianta
    }

}
