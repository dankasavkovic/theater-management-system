/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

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
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import kontroler.Controller;

/**
 *
 * @author danka
 */
public class ObradaKlijentskihZahteva extends Thread {

    Socket socket;
    Posiljalac posiljalac;
    Primalac primalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket socket) {
        this.socket = socket;
        posiljalac = new Posiljalac(socket);
        primalac = new Primalac(socket);
    }

    @Override
    public void run() {
        while (!kraj) {
            try {
                Zahtev zahtev = (Zahtev) primalac.primi();
                if (zahtev == null) {
                    System.out.println("Klijent prekinut. Zahtev null!");
                    prekini();
                    return;
                }

                Odgovor odgovor = new Odgovor();

                try {
                    boolean uspesno;
                    switch (zahtev.getOperacija()) {
                        case PRIJAVI_RADNIK_POZORISTA:
                            RadnikPozorista r = (RadnikPozorista) zahtev.getParametar();
                            r = Controller.getInstance().prijaviRadnikPozorista(r);
                            odgovor.setOdgovor(r);
                            break;
                        case VRATI_LISTU_SVI_GLEDALAC:
                            List<Gledalac> gledaoci = Controller.getInstance().vratiListuSviGledalac();
                            odgovor.setOdgovor(gledaoci);
                            break;
                        case VRATI_LISTU_SVI_RADNIK_POZORISTA:
                            List<RadnikPozorista> kupci = Controller.getInstance().vratiListuSviRadnikPozorista();
                            odgovor.setOdgovor(kupci);
                            break;
                        case VRATI_LISTU_SVI_PREDSTAVA:
                            List<Predstava> predstava = Controller.getInstance().vratiListuSviPredstava();
                            odgovor.setOdgovor(predstava);
                            break;
                        case KREIRAJ_RACUN:
                            Racun racun = (Racun) zahtev.getParametar();
                            uspesno = Controller.getInstance().kreirajRacun(racun);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case PROMENI_RACUN:
                            Racun ra = (Racun) zahtev.getParametar();
                            uspesno = Controller.getInstance().promeniRacun(ra);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case PRETRAZI_RACUN:
                            int idRacun = (int) zahtev.getParametar();
                            Racun racunSaStavkama = Controller.getInstance().pretraziRacun(idRacun);
                            odgovor.setOdgovor(racunSaStavkama);
                            break;
                        case VRATI_LISTU_RACUN:
                            RacunPretraga kriterijumR = (RacunPretraga) zahtev.getParametar();
                            List<Racun> listaR = Controller.getInstance().vratiListuRacun(kriterijumR);
                            odgovor.setOdgovor(listaR);
                            break;
                        case KREIRAJ_RADNIK_POZORISTA:
                            RadnikPozorista radnik = (RadnikPozorista) zahtev.getParametar();
                            uspesno = Controller.getInstance().kreirajRadnikPozorista(radnik);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case PROMENI_RADNIK_POZORISTA:
                            RadnikPozorista rp = (RadnikPozorista) zahtev.getParametar();
                            uspesno = Controller.getInstance().promeniRadnikPozorista(rp);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case OBRISI_RADNIK_POZORISTA:
                            RadnikPozorista radnikBrisanje = (RadnikPozorista) zahtev.getParametar();
                            uspesno = Controller.getInstance().obrisiRadnikPozorista(radnikBrisanje);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case PRETRAZI_RADNIK_POZORISTA:
                            int idRadnika = (int) zahtev.getParametar();
                            RadnikPozorista radnikObj = Controller.getInstance().pretraziRadnikPozorista(idRadnika);
                            odgovor.setOdgovor(radnikObj);
                            break;
                        case VRATI_LISTU_RADNIK_POZORISTA:
                            RadnikPozoristaPretraga kriterijumK = (RadnikPozoristaPretraga) zahtev.getParametar();
                            List<RadnikPozorista> listaK = Controller.getInstance().vratiListuRadnikPozorista(kriterijumK);
                            odgovor.setOdgovor(listaK);
                            break;
                        case UBACI_SPONZOR:
                            Sponzor sponzor = (Sponzor) zahtev.getParametar();
                            uspesno = Controller.getInstance().ubaciSponzor(sponzor);
                            odgovor.setOdgovor(uspesno);
                            break;
                        case PROMENI_SPONZOR:
                            Sponzor sponzorPromena = (Sponzor) zahtev.getParametar();
                            uspesno = Controller.getInstance().promeniSponzor(sponzorPromena);
                            odgovor.setOdgovor(uspesno);
                            break;
                        default:
                            System.out.println("Nepoznata operacija: " + zahtev.getOperacija());
                    }
                } catch (Exception e) {

                    e.printStackTrace();
                    odgovor.setOdgovor(e);
                }

                posiljalac.posalji(odgovor);

            } catch (Exception ex) {
                System.out.println("Klijent je prekinuo mrežnu vezu.");
                prekini();
            }
        }
    }

    public void prekini() {
        kraj = true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
}
