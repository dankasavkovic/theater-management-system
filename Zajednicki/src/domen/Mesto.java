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
public class Mesto implements OpstiDomenskiObjekat, Serializable {

    private int idMesta;
    private int brojMesta;
    private TipMesta tipMesta;

    public Mesto() {
    }

    public Mesto(int idMesta, int brojMesta, TipMesta tipMesta) {
        this.idMesta = idMesta;
        this.brojMesta = brojMesta;
        this.tipMesta = tipMesta;
    }

    public int getIdMesta() {
        return idMesta;
    }

    public void setIdMesta(int idMesta) {
        this.idMesta = idMesta;
    }

    public int getBrojMesta() {
        return brojMesta;
    }

    public void setBrojMesta(int brojMesta) {
        this.brojMesta = brojMesta;
    }

    public TipMesta getTipMesta() {
        return tipMesta;
    }

    public void setTipMesta(TipMesta tipMesta) {
        this.tipMesta = tipMesta;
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
        final Mesto other = (Mesto) obj;
        if (this.brojMesta != other.brojMesta) {
            return false;
        }
        return this.tipMesta == other.tipMesta;
    }

    @Override
    public String toString() {
        return "Mesto{" + "idMesta=" + idMesta + ", brojMesta=" + brojMesta + ", tipMesta=" + tipMesta + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "mesto";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("mesto.idMesta");
            int brojMesta = rs.getInt("mesto.brojMesta");
            TipMesta tipMesta = TipMesta.valueOf(rs.getString("mesto.tipMesta"));
            Mesto m = new Mesto(id, brojMesta, tipMesta);
            lista.add(m);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "brojMesta,tipMesta";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + brojMesta + "','" + tipMesta + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "mesto.idMesta = " + idMesta;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            int id = rs.getInt("mesto.idMesta");
            int brojMesta = rs.getInt("mesto.brojMesta");
            TipMesta tipMesta = TipMesta.valueOf(rs.getString("mesto.tipMesta"));
            Mesto m = new Mesto(id, brojMesta, tipMesta);
            return m;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "brojMesta='" + brojMesta + "', tipMesta='" + tipMesta.toString() + "'";
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        this.idMesta = id;
    }
}
