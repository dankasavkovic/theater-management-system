/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.login;

import domen.RadnikPozorista;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PrijavaRadnikPozoristaSO extends ApstraktnaGenerickaOperacija {

    RadnikPozorista radnik;

    @Override
    protected void preduslovi(Object param) throws Exception {
        RadnikPozorista r = (RadnikPozorista) param;
        if (r.getKorisnickoIme() == null || !r.getKorisnickoIme().contains("@")) {
            throw new Exception("Korisnicko ime mora biti uneto i mora sadrzati znak '@'!");
        }

        if (r.getLozinka() == null || r.getLozinka().length() < 5) {
            throw new Exception("Lozinka mora imati najmanje 5 karaktera!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<RadnikPozorista> radnici = broker.getAll((RadnikPozorista) param, null);

        for (RadnikPozorista r : radnici) {
            System.out.println("Pročitan radnik iz baze: " + r.getIme() + " (ID: " + r.getIdRadnika() + ")");

            if (r.equals((RadnikPozorista) param)) {
                radnik = r;
                System.out.println("Ulogovan radnik sa ID: " + radnik.getIdRadnika());
                return;
            }
        }
        radnik = null;
    }

    public RadnikPozorista getRadnik() {
        return radnik;
    }

    public void setRadnik(RadnikPozorista radnik) {
        this.radnik = radnik;
    }

}
