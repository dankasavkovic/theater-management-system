/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.OpstiDomenskiObjekat;
import domen.Predstava;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PretraziRacunSO extends ApstraktnaGenerickaOperacija {

    private Racun racun;

    public Racun getRacun() {
        return racun;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof Integer)) {
            throw new Exception("Parametar mora biti ID računa (Integer)");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        int idRacuna = (int) param;

        String uslovRacun = " WHERE idRacuna = " + idRacuna;
        List<OpstiDomenskiObjekat> objekti = broker.getAll(new Racun(), uslovRacun);
        if (objekti.isEmpty()) {
            throw new Exception("Račun ne postoji");
        }
        racun = (Racun) objekti.get(0);

        String uslovStavke = " WHERE idRacuna = " + idRacuna + " ORDER BY rbStavke";
        List<OpstiDomenskiObjekat> stavkeObj = broker.getAll(new StavkaRacuna(), uslovStavke);
        List<StavkaRacuna> stavke = new java.util.ArrayList<>();
        for (OpstiDomenskiObjekat odo : stavkeObj) {
            stavke.add((StavkaRacuna) odo);
        }

        for (StavkaRacuna s : stavke) {
            int idPredstave = s.getPredstava().getIdPredstave();
            String uslovPredstava = " WHERE idPredstave= " + idPredstave;
            List<OpstiDomenskiObjekat> predstavaList = broker.getAll(new Predstava(), uslovPredstava);
            if (!predstavaList.isEmpty()) {
                Predstava p = (Predstava) predstavaList.get(0);
                s.setPredstava(p);
            }
        }
        racun.setStavkeRacuna(stavke);
    }
}
