/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Racun;
import domen.StavkaRacuna;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class KreirajRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Racun)) {
            throw new Exception("Parametar mora biti Racun");
        }

        Racun r = (Racun) param;


        if (r.getDatum() == null) {
            throw new Exception("Datum racuna mora biti unet!");
        }

        if (r.getUkupanIznos() <= 0) {
            throw new Exception("Ukupan iznos mora biti veci od nule!");
        }

        if (r.getIdRadnika() <= 0) {
            throw new Exception("ID radnika mora biti veci od nule!");
        }

        if (r.getIdGledaoca() <= 0) {
            throw new Exception("ID gledaoca mora biti veci od nule!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun racun = (Racun) param;

        broker.add(racun);

        int rb = 1;
        for (StavkaRacuna sr : racun.getStavkeRacuna()) {
            sr.setRacun(racun);
            sr.setRbStavke(rb++);
            broker.add(sr);
        }
    }
}
