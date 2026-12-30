/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.radnikpozorista;

import domen.OpstiDomenskiObjekat;
import domen.RadnikPozorista;
import domen.RadnikPozoristaPretraga;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class VratiListuRadnikPozoristaSO extends ApstraktnaGenerickaOperacija {

    private List<RadnikPozorista> lista;

    public List<RadnikPozorista> getLista() {
        return lista;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (!(param instanceof RadnikPozoristaPretraga)) {
            throw new Exception("Parametar mora biti RadnikPozoristaPretraga");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        RadnikPozoristaPretraga r = (RadnikPozoristaPretraga) param;
        lista = new ArrayList<>();

        StringBuilder uslov = new StringBuilder(" WHERE 1=1");

        if (r.getIme() != null && !r.getIme().trim().isEmpty()) {
            uslov.append(" AND ime LIKE '%").append(r.getIme()).append("%'");
        }
        if (r.getPrezime() != null && !r.getPrezime().trim().isEmpty()) {
            uslov.append(" AND prezime LIKE '%").append(r.getPrezime()).append("%'");
        }
        if (r.getKorisnickoIme() != null && !r.getKorisnickoIme().trim().isEmpty()) {
            uslov.append(" AND korisnickoIme LIKE '%").append(r.getKorisnickoIme()).append("%'");
        }

        List<OpstiDomenskiObjekat> rezultat = broker.getAll(new RadnikPozorista(), uslov.toString());

        for (OpstiDomenskiObjekat odo : rezultat) {
            lista.add((RadnikPozorista) odo);
        }
    }
}
