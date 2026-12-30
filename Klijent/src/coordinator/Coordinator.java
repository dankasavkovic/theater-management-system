/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinator;

import domen.Racun;
import domen.RadnikPozorista;
import forme.FormaKreirajRacun;
import forme.FormaKreirajRadnikaPozorista;
import forme.FormaPretragaRacuna;
import forme.FormaPretragaRadnikPozorista;
import forme.FormaPrikaziRacun;
import forme.FormaPrikaziRadnikPozorista;
import forme.FormaPromeniRacun;
import forme.FormaPromeniRadnikaPozorista;
import forme.FormaUbaciSponzora;
import forme.GlavnaForma;
import forme.LogInForma;
import kontroler.GlavnaFormaKontroler;
import kontroler.KreirajRacunKontroler;
import kontroler.KreirajRadnikaPozoristaKontroler;
import kontroler.KreirajStavkaRacunaKontroler;
import kontroler.LoginKontroler;
import kontroler.PretragaRacunaKontroler;
import kontroler.PretragaRadnikPozoristaKontroler;
import kontroler.PrikaziRacunKontroler;
import kontroler.PrikaziRadnikPozoristaKontroler;
import kontroler.PromeniRacunKontroler;
import kontroler.PromeniRadnikPozoristaKontroler;
import kontroler.UbaciSponzoraKontroler;

/**
 *
 * @author danka
 */
public class Coordinator {

    private static Coordinator instance;
    private RadnikPozorista ulogovani;
    private LoginKontroler loginController;
    private GlavnaFormaKontroler glavnaFormaController;
    private PretragaRadnikPozoristaKontroler prikazRadnikaController;
    private PromeniRadnikPozoristaKontroler izmeniRadnikaController;
    private KreirajRadnikaPozoristaKontroler KreirajRadnikaController;
    private PretragaRacunaKontroler pretraziRacunController;
    private KreirajRacunKontroler kreirajRacunController;
    private KreirajStavkaRacunaKontroler kreirajStavkuRacunaController;
    private UbaciSponzoraKontroler ubaciSponzoraController;
    private PromeniRacunKontroler izmeniRacunController;
    private PrikaziRacunKontroler prikaziRacunController;
    private PrikaziRadnikPozoristaKontroler prikaziRadnikPozoristaController;

    private Coordinator() {
    }

    public static Coordinator getInstance() {
        if (instance == null) {
            instance = new Coordinator();
        }
        return instance;
    }

    public RadnikPozorista getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(RadnikPozorista ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void osveziTabeluKupaca() {
        if (prikazRadnikaController != null) {
            prikazRadnikaController.osveziTabelu();
        }
    }

    public void osveziPretraguRacuna() {
        if (pretraziRacunController != null) {
            pretraziRacunController.osveziPretragu();
        }
    }

    public void otvoriLoginFormu() {
        loginController = new LoginKontroler(new LogInForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController = new GlavnaFormaKontroler(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
    }

    public void otvoriPrikazRadnikaForma() {
        prikazRadnikaController = new PretragaRadnikPozoristaKontroler(new FormaPretragaRadnikPozorista());
        prikazRadnikaController.otvoriFormu();
    }

    public void otvoriIzmenaRadnikPozoristaForma(RadnikPozorista fl) {
        izmeniRadnikaController = new PromeniRadnikPozoristaKontroler(new FormaPromeniRadnikaPozorista(), fl);
        izmeniRadnikaController.otvoriFormu();
    }

    public void otvoriKreirajRadnikPozoristaForma() {
        KreirajRadnikaController = new KreirajRadnikaPozoristaKontroler(new FormaKreirajRadnikaPozorista());
        KreirajRadnikaController.otvoriFormu();
    }

    public void otvoriPretraziRacunForma() {
        pretraziRacunController = new PretragaRacunaKontroler(new FormaPretragaRacuna());
        pretraziRacunController.otvoriFormu();
    }

    public void otvoriKreirajRacunForma() {
        kreirajRacunController = new KreirajRacunKontroler(new FormaKreirajRacun());
        kreirajRacunController.otvoriFormu();
    }

    public void otvoriUbaciSponzoraForma() {
        ubaciSponzoraController = new UbaciSponzoraKontroler(new FormaUbaciSponzora());
        ubaciSponzoraController.otvoriFormu();
    }

    public void otvoriIzmeniRacunForma(Racun racun) {
        izmeniRacunController = new PromeniRacunKontroler(new FormaPromeniRacun(racun), racun);
        izmeniRacunController.otvoriFormu();
    }

    public void otvoriPrikaziRacunForma(Racun racun) {
        prikaziRacunController = new PrikaziRacunKontroler(new FormaPrikaziRacun(), racun);
        prikaziRacunController.otvoriFormu();
    }

    public void otvoriPrikaziRadnikPozoristaForma(RadnikPozorista fl) {
        prikaziRadnikPozoristaController = new PrikaziRadnikPozoristaKontroler(new FormaPrikaziRadnikPozorista(), fl);
        prikaziRadnikPozoristaController.otvoriFormu();
    }

}
