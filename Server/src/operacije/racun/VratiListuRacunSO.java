/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.OpstiDomenskiObjekat;
import domen.Racun;
import domen.RacunPretraga;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class VratiListuRacunSO extends ApstraktnaGenerickaOperacija {

    private List<Racun> lista;

    public List<Racun> getLista() {
        return lista;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (param == null || !(param instanceof RacunPretraga)) {
            throw new Exception("Parametar mora biti RacunPretraga");
        } else {
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        RacunPretraga k = (RacunPretraga) param;

        StringBuilder uslov = new StringBuilder(" WHERE 1=1");

        if (k.getRadnikId() != null) {
            uslov.append(" AND idRadnika = ").append(k.getRadnikId());
        }

        if (k.getGledalacId() != null) {
            uslov.append(" AND idGledaoca = ").append(k.getGledalacId());
        }

        if (k.getDatumOd() != null) {
            uslov.append(" AND datum >= '").append(k.getDatumOd()).append("'");
        }
        if (k.getDatumDo() != null) {
            uslov.append(" AND datum <= '").append(k.getDatumDo()).append("'");
        }

        if (k.getIznosOd() != null) {
            uslov.append(" AND ukupanIznos >= ").append(k.getIznosOd());
        }
        if (k.getIznosDo() != null) {
            uslov.append(" AND ukupanIznos <= ").append(k.getIznosDo());
        }

        if (k.getPredstavaId() != null) {
            uslov.append(" AND EXISTS (SELECT 1 FROM stavkaracuna sr WHERE sr.idRacuna = racun.idRacuna AND sr.idPredstave = ")
                    .append(k.getPredstavaId()).append(")");
        }

        System.out.println("SQL upit: SELECT * FROM racun " + uslov.toString());
        List<OpstiDomenskiObjekat> objekti = broker.getAll(new Racun(), uslov.toString());
        System.out.println("Broj pronađenih računa: " + objekti.size());

        lista = new ArrayList<>();
        for (OpstiDomenskiObjekat odo : objekti) {
            lista.add((Racun) odo);
        }
    }
}
