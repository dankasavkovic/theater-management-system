/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.Gledalac;
import domen.Racun;
import domen.RadnikPozorista;
import forme.FormaPrikaziRacun;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import modeli.ModelTabeleStavkaRacuna;

/**
 *
 * @author danka
 */
public class PrikaziRacunKontroler {
    private FormaPrikaziRacun forma;
    private Racun racun;
    private ModelTabeleStavkaRacuna modelStavke;
    private List<Gledalac> gledaoci;

    public PrikaziRacunKontroler(FormaPrikaziRacun forma, Racun racun) {
        this.forma = forma;
        this.racun = racun;
        this.modelStavke = new ModelTabeleStavkaRacuna();
        forma.getjTable1().setModel(modelStavke);
        ucitajGledaoce();
        popuniPodatke();
        forma.getjButtonZatvoriPrikaz().addActionListener(e -> forma.dispose());
        JOptionPane.showMessageDialog(null, "Sistem je nasao racun.");
        forma.setVisible(true);
    }

    private void ucitajGledaoce() {
        try {
            gledaoci = Komunikacija.getInstance().vratiListuSviGledalac();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(forma, "Greska pri ucitavanju gledalaca.");
        }
    }

    private void popuniPodatke() {
        forma.getjTextFieldDatum().setText(racun.getDatum().toString());
        forma.getjTextFieldRadnik().setText(Coordinator.getInstance().getUlogovani().toString());
        String gledalacIme = "Nepoznat";
        if (gledaoci != null) {
            for (Gledalac g : gledaoci) {
                if (g.getIdGledaoca()== racun.getIdGledaoca()) {
                    gledalacIme = g.toString();
                    break;
                }
            }
        }
        forma.getjTextFieldGledalac().setText(gledalacIme);
        forma.getjTextFieldUkupanIznos().setText(String.valueOf(racun.getUkupanIznos()));
        modelStavke.setStavkeRacuna(racun.getStavkeRacuna());
    }

    public void otvoriFormu() {
        forma.setVisible(true);
    }
}
