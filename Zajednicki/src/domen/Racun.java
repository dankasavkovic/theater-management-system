/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danka
 */
public class Racun implements OpstiDomenskiObjekat, Serializable {

    private int idRacuna;
    private LocalDate datum;
    private int ukupanIznos;
    private int idRadnika;
    private int idGledaoca;
    private List<StavkaRacuna> stavkeRacuna;

    public Racun() {
    }

    public Racun(int idRacuna, LocalDate datum, int ukupanIznos, int idRadnika, int idGledaoca) {
        this.idRacuna = idRacuna;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.idRadnika = idRadnika;
        this.idGledaoca = idGledaoca;
    }

    public int getIdRacuna() {
        return idRacuna;
    }

    public void setIdRacuna(int idRacuna) {
        this.idRacuna = idRacuna;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public int getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(int iznos) {
        this.ukupanIznos = iznos;
    }

    public int getIdRadnika() {
        return idRadnika;
    }

    public void setIdRadnika(int idRadnika) {
        this.idRadnika = idRadnika;
    }

    public int getIdGledaoca() {
        return idGledaoca;
    }

    public void setIdGledaoca(int idGledaoca) {
        this.idGledaoca = idGledaoca;
    }

    public List<StavkaRacuna> getStavkeRacuna() {
        return stavkeRacuna;
    }

    public void setStavkeRacuna(List<StavkaRacuna> stavkeRacuna) {
        this.stavkeRacuna = stavkeRacuna;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Racun other = (Racun) obj;
        return this.idRacuna == other.idRacuna;
    }

    @Override
    public String toString() {
        return "Racun{" + "idRacuna=" + idRacuna + ", datum=" + datum + ", ukupanIznos=" + ukupanIznos + ", idRadnika=" + idRadnika + ", idGledaoca=" + idGledaoca + ", stavkeRacuna=" + stavkeRacuna + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "racun";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Racun r = new Racun();
            r.setIdRacuna(rs.getInt("racun.idRacuna"));
            r.setDatum(rs.getDate("racun.datum").toLocalDate());
            r.setUkupanIznos(rs.getInt("racun.ukupanIznos"));
            r.setIdRadnika(rs.getInt("idRadnika"));
            r.setIdGledaoca(rs.getInt("idGledaoca"));
            lista.add(r);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum,ukupanIznos,idRadnika,idGledaoca";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + datum + "'," + ukupanIznos + "," + idRadnika + "," + idGledaoca;

    }

    @Override
    public String vratiPrimarniKljuc() {
        return "racun.idRacuna=" + idRacuna;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            Racun r = new Racun();
            r.setIdRacuna(rs.getInt("racun.idRacuna"));
            r.setDatum(rs.getDate("racun.datum").toLocalDate());
            r.setUkupanIznos(rs.getInt("racun.ukupanIznos"));
            r.setIdRadnika(rs.getInt("idRadnika"));
            r.setIdGledaoca(rs.getInt("idGledaoca"));
            return r;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datum='" + datum + "', ukupanIznos=" + ukupanIznos + ", idRadnika=" + idRadnika + ", idGledaoca=" + idGledaoca;
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        this.idRacuna = id;
    }
}
