/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import domen.Gledalac;
import domen.Predstava;
import domen.Racun;
import domen.RacunPretraga;
import domen.RadnikPozorista;
import domen.RadnikPozoristaPretraga;
import domen.Sponzor;
import java.util.List;
import operacija.login.PrijavaRadnikPozoristaSO;
import operacije.gledalac.VratiListuSviGledalacSO;
import operacije.predstava.VratiListuSviPredstavaSO;
import operacije.racun.KreirajRacunSO;
import operacije.racun.PretraziRacunSO;
import operacije.racun.PromeniRacunSO;
import operacije.racun.VratiListuRacunSO;
import operacije.radnikpozorista.KreirajRadnikPozoristaSO;
import operacije.radnikpozorista.ObrisiRadnikPozoristaSO;
import operacije.radnikpozorista.PretraziRadnikPozoristaSO;
import operacije.radnikpozorista.PromeniRadnikPozoristaSO;
import operacije.radnikpozorista.VratiListuRadnikPozoristaSO;
import operacije.radnikpozorista.VratiListuSviRadnikPozoristaSO;
import operacije.sponzor.PromeniSponzorSO;
import operacije.sponzor.UbaciSponzorSO;

/**
 *
 * @author danka
 */
public class Controller {

    private static Controller instance;

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public RadnikPozorista prijaviRadnikPozorista(RadnikPozorista r) throws Exception {
        PrijavaRadnikPozoristaSO pr = new PrijavaRadnikPozoristaSO();
        pr.izvrsi(r, null);
        return pr.getRadnik();
    }

    public List<Gledalac> vratiListuSviGledalac() throws Exception {
        VratiListuSviGledalacSO so = new VratiListuSviGledalacSO();
        so.izvrsi(null, null);
        return so.getLista();
    }

    public List<RadnikPozorista> vratiListuSviRadnikPozorista() throws Exception {
        VratiListuSviRadnikPozoristaSO so = new VratiListuSviRadnikPozoristaSO();
        so.izvrsi(null, null);
        return so.getLista();
    }

    public List<Predstava> vratiListuSviPredstava() throws Exception {
        VratiListuSviPredstavaSO so = new VratiListuSviPredstavaSO();
        so.izvrsi(null, null);
        return so.getLista();
    }

    public boolean kreirajRacun(Racun racun) {
        try {
            KreirajRacunSO so = new KreirajRacunSO();
            so.izvrsi(racun, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean promeniRacun(Racun racun) {
        try {
            PromeniRacunSO so = new PromeniRacunSO();
            so.izvrsi(racun, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public Racun pretraziRacun(int idRacuna) throws Exception {
        PretraziRacunSO so = new PretraziRacunSO();
        so.izvrsi(idRacuna, null);
        return so.getRacun();
    }

    public List<Racun> vratiListuRacun(RacunPretraga kriterijum) throws Exception {
        VratiListuRacunSO so = new VratiListuRacunSO();
        so.izvrsi(kriterijum, null);
        return so.getLista();
    }

    public boolean kreirajRadnikPozorista(RadnikPozorista radnik) {
        try {
            KreirajRadnikPozoristaSO so = new KreirajRadnikPozoristaSO();
            so.izvrsi(radnik, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean promeniRadnikPozorista(RadnikPozorista radnik) {
        try {
            PromeniRadnikPozoristaSO so = new PromeniRadnikPozoristaSO();
            so.izvrsi(radnik, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean obrisiRadnikPozorista(RadnikPozorista radnik) {
        try {
            ObrisiRadnikPozoristaSO so = new ObrisiRadnikPozoristaSO();
            so.izvrsi(radnik, null);
            return true;
        } catch (Exception e) {
            //return false;
            e.printStackTrace();
            return false;
        }
    }

    public RadnikPozorista pretraziRadnikPozorista(int idRadnika) throws Exception {
        PretraziRadnikPozoristaSO so = new PretraziRadnikPozoristaSO();
        so.izvrsi(idRadnika, null);
        return so.getRadnik();
    }

    public List<RadnikPozorista> vratiListuRadnikPozorista(RadnikPozoristaPretraga kriterijum) throws Exception {
        VratiListuRadnikPozoristaSO so = new VratiListuRadnikPozoristaSO();
        so.izvrsi(kriterijum, null);
        return so.getLista();
    }

    public boolean ubaciSponzor(Sponzor sponzor) {
        try {
            UbaciSponzorSO so = new UbaciSponzorSO();
            so.izvrsi(sponzor, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean promeniSponzor(Sponzor sponzor) {
        try {
            PromeniSponzorSO so = new PromeniSponzorSO();
            so.izvrsi(sponzor, null);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
