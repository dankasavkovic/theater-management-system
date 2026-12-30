/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author danka
 */
public class Predstava implements OpstiDomenskiObjekat, Serializable {

    private int idPredstave;
    private String naziv;
    private String zanr;
    private int trajanje;
    private int cenaKarte;

    public Predstava() {
    }

    public Predstava(int idPredstave, String naziv, String zanr, int trajanje, int cenaKarte) {
        this.idPredstave = idPredstave;
        this.naziv = naziv;
        this.zanr = zanr;
        this.trajanje = trajanje;
        this.cenaKarte = cenaKarte;
    }

    public int getIdPredstave() {
        return idPredstave;
    }

    public void setIdPredstave(int idPredstave) {
        this.idPredstave = idPredstave;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getZanr() {
        return zanr;
    }

    public void setZanr(String zanr) {
        this.zanr = zanr;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public void setTrajanje(int trajanje) {
        this.trajanje = trajanje;
    }

    public int getCenaKarte() {
        return cenaKarte;
    }

    public void setCenaKarte(int cenaKarte) {
        this.cenaKarte = cenaKarte;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Predstava other = (Predstava) obj;
        if (!Objects.equals(this.naziv, other.naziv)) {
            return false;
        }
        return Objects.equals(this.zanr, other.zanr);
    }

    @Override
    public String toString() {
        return naziv;
    }

    @Override
    public String vratiNazivTabele() {
        return "predstava";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("predstava.IdPredstave");
            String naziv = rs.getString("predstava.naziv");
            String zanr = rs.getString("predstava.zanr");
            int trajanje = rs.getInt("predstava.trajanje");
            int cenaKarte = rs.getInt("predstava.cenaKarte");
            Predstava p = new Predstava(id, naziv, zanr, trajanje, cenaKarte);
            lista.add(p);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,zanr,trajanje,cenaKarte";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "'," + zanr + "," + trajanje + ",'" + cenaKarte + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "predstava.idPredstave = " + idPredstave;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            int id = rs.getInt("predstava.IdPredstave");
            String naziv = rs.getString("predstava.naziv");
            String zanr = rs.getString("predstava.zanr");
            int trajanje = rs.getInt("predstava.trajanje");
            int cenaKarte = rs.getInt("predstava.cenaKarte");
            Predstava p = new Predstava(id, naziv, zanr, trajanje, cenaKarte);

            return p;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='" + naziv + "', zanr=" + zanr + ", trajanje=" + trajanje + ", cenaKarte='" + cenaKarte + "'";

    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
