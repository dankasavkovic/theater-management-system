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
import java.util.Objects;

/**
 *
 * @author danka
 */
public class Donacija implements OpstiDomenskiObjekat, Serializable {

    private RadnikPozorista radnik;
    private Sponzor sponzor;
    private int iznos;
    private LocalDate datum;

    public Donacija() {
    }

    public Donacija(RadnikPozorista radnik, Sponzor sponzor, int iznos, LocalDate datum) {
        this.radnik = radnik;
        this.sponzor = sponzor;
        this.iznos = iznos;
        this.datum = datum;
    }

    public RadnikPozorista getRadnik() {
        return radnik;
    }

    public void setRadnik(RadnikPozorista radnik) {
        this.radnik = radnik;
    }

    public Sponzor getSponzor() {
        return sponzor;
    }

    public void setSponzor(Sponzor sponzor) {
        this.sponzor = sponzor;
    }

    public int getIznos() {
        return iznos;
    }

    public void setIznos(int iznos) {
        this.iznos = iznos;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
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
        final Donacija other = (Donacija) obj;
        if (!Objects.equals(this.radnik, other.radnik)) {
            return false;
        }
        return Objects.equals(this.sponzor, other.sponzor);
    }

    @Override
    public String toString() {
        return "Donacija{" + "radnik=" + radnik + ", sponzor=" + sponzor + ", iznos=" + iznos + ", datum=" + datum + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "donacija";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();

        while (rs.next()) {
            RadnikPozorista r = new RadnikPozorista();
            r.setIdRadnika(rs.getInt("donacija.idRadnika"));

            Sponzor s = new Sponzor();
            s.setIdSponzora(rs.getInt("donacija.idSponzora"));

            int iznos = rs.getInt("donacija.iznos");
            LocalDate datum = rs.getDate("donacija.datum").toLocalDate();

            Donacija d = new Donacija(r, s, iznos, datum);
            lista.add(d);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idRadnika,idSponzora,iznos,datum";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return radnik.getIdRadnika() + "," + sponzor.getIdSponzora() + ",'" + iznos + "','" + datum;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "donacija.idRadnika=" + radnik.getIdRadnika() + " AND " + "donacija.idSponzora=" + sponzor.getIdSponzora();
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            RadnikPozorista r = new RadnikPozorista();
            r.setIdRadnika(rs.getInt("donacija.idRadnika"));

            Sponzor s = new Sponzor();
            s.setIdSponzora(rs.getInt("donacija.idSponzora"));

            int iznos = rs.getInt("donacija.iznos");
            LocalDate datum = rs.getDate("donacija.datum").toLocalDate();

            Donacija d = new Donacija(r, s, iznos, datum);
            return d;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "iznos='" + iznos + "', datum='" + datum;
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
