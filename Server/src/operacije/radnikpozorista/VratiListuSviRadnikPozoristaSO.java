/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.radnikpozorista;

import domen.OpstiDomenskiObjekat;
import domen.RadnikPozorista;
import java.util.ArrayList;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class VratiListuSviRadnikPozoristaSO extends ApstraktnaGenerickaOperacija {

    private List<RadnikPozorista> lista;

    public List<RadnikPozorista> getLista() {
        return lista;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        lista = new ArrayList<>();

        List<OpstiDomenskiObjekat> radnici = broker.getAll(new RadnikPozorista(), null);

        for (OpstiDomenskiObjekat odo : radnici) {
            lista.add((RadnikPozorista) odo);
        }
    }

}
