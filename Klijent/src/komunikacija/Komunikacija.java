/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import domen.Gledalac;
import domen.Predstava;
import domen.Racun;
import domen.RacunPretraga;
import domen.RadnikPozorista;
import domen.RadnikPozoristaPretraga;
import domen.Sponzor;
import java.io.IOException;
import java.net.Socket;
import java.util.List;

/**
 *
 * @author danka
 */
public class Komunikacija {

    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private static Komunikacija instance;

    private Komunikacija() {
    }

    public static Komunikacija getInstance() {
        if (instance == null) {
            instance = new Komunikacija();
        }
        return instance;
    }

    public void konekcija() {
        try {
            socket = new Socket("localhost", 9000);
            posiljalac = new Posiljalac(socket);
            primalac = new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Neuspesno povezivanje!");
        }
    }

    public RadnikPozorista prijaviRadnikPozorista(String korisnickoIme, String lozinka) {
        try {
            RadnikPozorista p = new RadnikPozorista();
            p.setKorisnickoIme(korisnickoIme);
            p.setLozinka(lozinka);
            Zahtev zahtev = new Zahtev(Operacija.PRIJAVI_RADNIK_POZORISTA, p);
            posiljalac.posalji(zahtev);
            Odgovor o = (Odgovor) primalac.primi();
            p = (RadnikPozorista) o.getOdgovor();
            return p;
        } catch (Exception e) {
            return null;
        }
    }

    public List<Gledalac> vratiListuSviGledalac() throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.VRATI_LISTU_SVI_GLEDALAC, null);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof List) {
            return (List<Gledalac>) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode vratiListuSviGledalac");
        }
    }
    
    public List<RadnikPozorista> vratiListuSviRadnikPozorista() throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.VRATI_LISTU_SVI_RADNIK_POZORISTA, null);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof List) {
            return (List<RadnikPozorista>) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode vratiListuSviGledalac");
        }
    }

    public List<Predstava> vratiListuSviPredstava() throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.VRATI_LISTU_SVI_PREDSTAVA, null);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof List) {
            return (List<Predstava>) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode vratiListuSviPredstava");
        }
    }

    public boolean kreirajRacun(Racun racun) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.KREIRAJ_RACUN, racun);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode kreirajRacun");
        }
    }

    public boolean promeniRacun(Racun racun) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PROMENI_RACUN, racun);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode promeniRacun");
        }
    }

    public Racun pretraziRacun(int idRacun) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PRETRAZI_RACUN, idRacun);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Racun) {
            return (Racun) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode pretraziRacun");
        }
    }

    public List<Racun> vratiListuRacun(RacunPretraga pretraga) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.VRATI_LISTU_RACUN, pretraga);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof List) {
            return (List<Racun>) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode vratiListuRacun");
        }
    }

    public boolean kreirajRadnikPozorista(RadnikPozorista radnik) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.KREIRAJ_RADNIK_POZORISTA, radnik);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode kreirajRadnikPozorista");
        }
    }

    public boolean promeniRadnikPozorista(RadnikPozorista radnik) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PROMENI_RADNIK_POZORISTA, radnik);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode promeniRadnikPozorista");
        }
    }

    public boolean obrisiRadnikPozorista(RadnikPozorista radnik) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_RADNIK_POZORISTA, radnik);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode obrisiRadnikPozorista");
        }
    }

    public RadnikPozorista pretraziRadnikPozorista(int idRadnika) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PRETRAZI_RADNIK_POZORISTA, idRadnika);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof RadnikPozorista) {
            return (RadnikPozorista) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode pretraziRadnikPozorista");
        }
    }

    public List<RadnikPozorista> vratiListuRadnikPozorista(RadnikPozoristaPretraga kriterijum) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.VRATI_LISTU_RADNIK_POZORISTA, kriterijum);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof List) {
            return (List<RadnikPozorista>) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode vratiListuRadnikPozorista");
        }
    }

    public boolean ubaciSponzor(Sponzor s) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.UBACI_SPONZOR, s);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode ubaciSponzor");
        }
    }

    public boolean promeniSponzor(Sponzor s) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PROMENI_SPONZOR, s);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getOdgovor() instanceof Boolean) {
            return (boolean) odgovor.getOdgovor();
        } else {
            throw new Exception("Greska prilikom poziva metode promeniSponzor");
        }
    }
}
