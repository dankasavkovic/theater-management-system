/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;

/**
 *
 * @author danka
 */
public class RadnikPozoristaPretraga implements Serializable {

    private String ime;
    private String prezime;
    private String korisnickoIme;

    public RadnikPozoristaPretraga() {
    }

    public RadnikPozoristaPretraga(String ime, String prezime, String korisnickoIme) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;

    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }
}
