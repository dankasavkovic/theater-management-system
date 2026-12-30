/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.radnikpozorista;

import domen.RadnikPozorista;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PromeniRadnikPozoristaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (!(param instanceof RadnikPozorista)) {
            throw new Exception("Parametar mora biti RadnikPozorista");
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
        RadnikPozorista r = (RadnikPozorista) param;

        RadnikPozorista noviRadnik = new RadnikPozorista();
        noviRadnik.setIdRadnika(r.getIdRadnika());
        noviRadnik.setIme(r.getIme());
        noviRadnik.setPrezime(r.getPrezime());
        noviRadnik.setKorisnickoIme(r.getKorisnickoIme());
        noviRadnik.setLozinka(r.getLozinka());

        broker.edit(noviRadnik);

        r.setIdRadnika(noviRadnik.getIdRadnika());
    }
}
