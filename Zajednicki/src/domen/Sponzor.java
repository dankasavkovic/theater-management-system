/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author danka
 */
public class Sponzor implements OpstiDomenskiObjekat, Serializable {

    private int idSponzora;
    private String naziv;
    private TipSponzora tip;
    private String kontaktTelefon;
    private List<Donacija> donacije;

    public Sponzor() {
    }

    public Sponzor(int idSponzora, String naziv, TipSponzora tip, String kontaktTelefon) {
        this.idSponzora = idSponzora;
        this.naziv = naziv;
        this.tip = tip;
        this.kontaktTelefon = kontaktTelefon;
    }

    public int getIdSponzora() {
        return idSponzora;
    }

    public void setIdSponzora(int idSponzora) {
        this.idSponzora = idSponzora;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public TipSponzora getTip() {
        return tip;
    }

    public void setTip(TipSponzora tip) {
        this.tip = tip;
    }

    public String getKontaktTelefon() {
        return kontaktTelefon;
    }

    public void setKontaktTelefon(String kontaktTelefon) {
        this.kontaktTelefon = kontaktTelefon;
    }

    public List<Donacija> getDonacije() {
        return donacije;
    }

    public void setDonacije(List<Donacija> donacije) {
        this.donacije = donacije;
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
        final Sponzor other = (Sponzor) obj;
        return this.idSponzora == other.idSponzora;
    }

    @Override
    public String toString() {
        return "Sponzor{" + "idSponzora=" + idSponzora + ", naziv=" + naziv + ", tip=" + tip + ", kontaktTelefon=" + kontaktTelefon + ", donacije=" + donacije + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "sponzor";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int id = rs.getInt("sponzor.idSponzora");
            String naziv = rs.getString("sponzor.naziv");
            TipSponzora tip = TipSponzora.valueOf(rs.getString("sponzor.tip"));
            String kontaktTelefon = rs.getString("sponzor.kontaktTelefon");

            Sponzor s = new Sponzor(id, naziv, tip, kontaktTelefon);
            lista.add(s);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,tip,kontaktTelefon";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "','" + tip + "','" + kontaktTelefon + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "sponzor.idSponzora = " + idSponzora;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            int id = rs.getInt("sponzor.idSponzora");
            String naziv = rs.getString("sponzor.naziv");
            TipSponzora tip = TipSponzora.valueOf(rs.getString("sponzor.tip"));
            String kontaktTelefon = rs.getString("sponzor.kontaktTelefon");

            Sponzor s = new Sponzor(id, naziv, tip, kontaktTelefon);
            return s;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv='" + naziv + "', tip='" + tip.toString() + "', kontaktTelefon=" + kontaktTelefon;
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        this.idSponzora = id;
    }

}
