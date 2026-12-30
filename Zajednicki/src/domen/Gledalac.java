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
public class Gledalac implements OpstiDomenskiObjekat, Serializable{
    private int idGledaoca;
    private String ime;
    private String prezime;
    private String kontaktTelefon;
    private int idMesta;

    public Gledalac() {
    }

    public Gledalac(int idGledaoca, String ime, String prezime, String kontaktTelefon, int idMesta) {
        this.idGledaoca = idGledaoca;
        this.ime = ime;
        this.prezime = prezime;
        this.kontaktTelefon = kontaktTelefon;
        this.idMesta = idMesta;
    }

    public int getIdGledaoca() {
        return idGledaoca;
    }

    public void setIdGledaoca(int idGledaoca) {
        this.idGledaoca = idGledaoca;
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

    public String getKontaktTelefon() {
        return kontaktTelefon;
    }

    public void setKontaktTelefon(String kontaktTelefon) {
        this.kontaktTelefon = kontaktTelefon;
    }

    public int getIdMesta() {
        return idMesta;
    }

    public void setIdMesta(int idMesta) {
        this.idMesta = idMesta;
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
        final Gledalac other = (Gledalac) obj;
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        return Objects.equals(this.prezime, other.prezime);
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }
    
    @Override
    public String vratiNazivTabele() {
        return "gledalac";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int idGledaoca = rs.getInt("gledalac.idGledaoca");
            String ime = rs.getString("gledalac.ime");
            String prezime = rs.getString("gledalac.prezime");
            String kontaktTelefon = rs.getString("gledalac.telefon");
            int idMesta = rs.getInt("gledalac.idMesta");
            Gledalac g = new Gledalac(idGledaoca, ime, prezime, kontaktTelefon, idMesta);
            lista.add(g);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,kontaktTelefon,idMesta";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "','" + prezime + "','" + kontaktTelefon + "','" + idMesta + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "gledalac.idGledaoca = " + idGledaoca;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if(rs.next()) {
            int idGledaoca = rs.getInt("gledalac.idGledaoca");
            String ime = rs.getString("gledalac.ime");
            String prezime = rs.getString("gledalac.prezime");
            String kontaktTelefon = rs.getString("gledalac.telefon");
            int idMesta = rs.getInt("gledalac.idMesta");
            Gledalac g = new Gledalac(idGledaoca, ime, prezime, kontaktTelefon, idMesta);
            return g;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime='"+ime+"', prezime='"+prezime+"', kontaktTelefon='"+kontaktTelefon+"', idMesta='"+idMesta+"'";
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        this.idGledaoca = id;
    }
}
