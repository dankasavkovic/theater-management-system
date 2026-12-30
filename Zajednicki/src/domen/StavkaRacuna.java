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
public class StavkaRacuna implements OpstiDomenskiObjekat, Serializable {

    private Racun racun;
    private int rbStavke;
    private int osnovnaCena;
    private int kolicina;
    private int iznos;
    private Predstava predstava;

    public StavkaRacuna() {
    }

    public StavkaRacuna(Racun racun, int rbStavke, int osnovnaCena, int kolicina, int iznos, Predstava predstava) {
        this.racun = racun;
        this.rbStavke = rbStavke;
        this.osnovnaCena = osnovnaCena;
        this.kolicina = kolicina;
        this.iznos = iznos;
        this.predstava = predstava;
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public int getRbStavke() {
        return rbStavke;
    }

    public void setRbStavke(int rbStavke) {
        this.rbStavke = rbStavke;
    }

    public int getOsnovnaCena() {
        return osnovnaCena;
    }

    public void setOsnovnaCena(int osnovnaCena) {
        this.osnovnaCena = osnovnaCena;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public int getIznos() {
        return iznos;
    }

    public void setIznos(int iznos) {
        this.iznos = iznos;
    }

    public Predstava getPredstava() {
        return predstava;
    }

    public void setPredstava(Predstava predstava) {
        this.predstava = predstava;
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        return this.rbStavke == other.rbStavke;
    }

    @Override
    public String toString() {
        return "StavkaRacuna{" + "racun=" + racun + ", rbStavke=" + rbStavke + ", osnovnaCena=" + osnovnaCena + ", kolicina=" + kolicina + ", iznos=" + iznos + ", predstava=" + predstava + '}';
    }

    @Override
    public String vratiNazivTabele() {
        return "stavkaracuna";
    }

    @Override
    public List<OpstiDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Racun r = new Racun();
            r.setIdRacuna(rs.getInt("stavkaracuna.idRacuna"));
            Predstava p = new Predstava();
            p.setIdPredstave(rs.getInt("stavkaracuna.idPredstave"));
            StavkaRacuna sr = new StavkaRacuna();
            sr.setRacun(r);
            sr.setRbStavke(rs.getInt("stavkaracuna.rbStavke"));
            sr.setOsnovnaCena(rs.getInt("stavkaracuna.osnovnaCena"));
            sr.setKolicina(rs.getInt("stavkaracuna.kolicina"));
            sr.setIznos(rs.getInt("stavkaracuna.iznos"));
            sr.setPredstava(p);
            lista.add(sr);
        }
        return lista;
    }

    /*@Override
    public String vratiKoloneZaUbacivanje() {
        return "idRacuna,osnovnaCena,kolicina,iznos,idPredstave";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return racun.getIdRacuna() + "," + osnovnaCena + "," + kolicina + "," + iznos + "," + predstava.getIdPredstave();
    }*/
    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idRacuna,rbStavke,osnovnaCena,kolicina,iznos,idPredstave";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return racun.getIdRacuna() + "," + rbStavke + "," + osnovnaCena + "," + kolicina + "," + iznos + "," + predstava.getIdPredstave();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "stavkaracuna.idRacuna=" + racun.getIdRacuna() + " AND " + "stavkaracuna.rbStavke=" + rbStavke;
    }

    @Override
    public OpstiDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        if (rs.next()) {
            Racun r = new Racun();
            r.setIdRacuna(rs.getInt("stavkaracuna.idRacuna"));
            Predstava p = new Predstava();
            p.setIdPredstave(rs.getInt("stavkaracuna.idPredstave"));
            StavkaRacuna sr = new StavkaRacuna();
            sr.setRacun(r);
            sr.setRbStavke(rs.getInt("stavkaracuna.rbStavke"));
            sr.setOsnovnaCena(rs.getInt("stavkaracuna.osnovnaCena"));
            sr.setKolicina(rs.getInt("stavkaracuna.kolicina"));
            sr.setIznos(rs.getInt("stavkaracuna.iznos"));
            sr.setPredstava(p);
            return sr;
        }
        return null;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "osnovnaCena=" + osnovnaCena + ", kolicina=" + kolicina + ", iznos=" + iznos + ", idPredstave=" + predstava.getIdPredstave();
    }

    @Override
    public void vratiGenerisaniKljuc(int id) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
