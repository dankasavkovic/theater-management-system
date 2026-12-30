/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.OpstiDomenskiObjekat;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PromeniRacunSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Racun)) {
            throw new Exception("Parametar mora biti Racun");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun racun = (Racun) param;
        broker.edit(racun);

        String uslov = "WHERE idRacuna = " + racun.getIdRacuna();
        List<OpstiDomenskiObjekat> stavke = broker.getAll(new StavkaRacuna(), uslov);

        List<StavkaRacuna> stareStavke = new ArrayList<>();
        for (OpstiDomenskiObjekat odo : stavke) {
            stareStavke.add((StavkaRacuna) odo);
        }

        List<StavkaRacuna> noveStavke = racun.getStavkeRacuna();

        for (StavkaRacuna stara : stareStavke) {
            boolean postojiUNovoj = false;
            for (StavkaRacuna nova : noveStavke) {
                if (stara.getRbStavke()== nova.getRbStavke()) {
                    postojiUNovoj = true;
                    break;
                }
            }
            if (!postojiUNovoj) {
                stara.setRacun(racun);
                broker.delete(stara);
            }
        }

        for (StavkaRacuna nova : noveStavke) {
            nova.setRacun(racun);
            boolean postojalaUStaroj = false;
            for (StavkaRacuna stara : stareStavke) {
                if (nova.getRbStavke()== stara.getRbStavke()) {
                    postojalaUStaroj = true;
                    break;
                }
            }

            if (postojalaUStaroj) {
                broker.edit(nova);
            } else {
                broker.add(nova);
            }
        }
    }
}
