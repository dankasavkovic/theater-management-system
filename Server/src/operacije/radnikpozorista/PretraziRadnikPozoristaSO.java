/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.radnikpozorista;

import domen.OpstiDomenskiObjekat;
import domen.RadnikPozorista;
import java.util.List;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PretraziRadnikPozoristaSO extends ApstraktnaGenerickaOperacija {

    private RadnikPozorista radnik;

    public RadnikPozorista getRadnik() {
        return radnik;
    }

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (!(param instanceof Integer)) {
            throw new Exception("Parametar mora biti ID radnika pozorista (Integer)");
        }
        
        RadnikPozorista r = (RadnikPozorista) param;


        if (r.getIme() == null || r.getIme().trim().isEmpty()) {
            throw new Exception("Ime radnika mora biti uneto!");
        }

        if (r.getPrezime() == null || r.getPrezime().trim().isEmpty()) {
            throw new Exception("Prezime radnika mora biti uneto!");
        }

        if (r.getKorisnickoIme() == null || !r.getKorisnickoIme().contains("@")) {
            throw new Exception("Korisnicko ime mora biti uneto i mora sadrzati znak '@'!");
        }

        if (r.getLozinka() == null || r.getLozinka().length() < 5) {
            throw new Exception("Lozinka mora imati najmanje 5 karaktera!");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        int id = (int) param;

        String uslov = " WHERE idRadnika = " + id;

        List<OpstiDomenskiObjekat> lista = broker.getAll(new RadnikPozorista(), uslov);

        if (!lista.isEmpty()) {
            radnik = (RadnikPozorista) lista.get(0);
            return;
        }

        throw new Exception("Radnik pozorišta sa ID " + id + " ne postoji u bazi!");

    }

}
