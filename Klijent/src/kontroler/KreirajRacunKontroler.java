/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import coordinator.Coordinator;
import domen.Gledalac;
import domen.Predstava;
import domen.Racun;
import domen.RadnikPozorista;
import domen.StavkaRacuna;
import forme.FormaKreirajRacun;
import forme.FormaKreirajStavkeRacuna;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import modeli.ModelTabeleStavkaRacuna;

/**
 *
 * @author danka
 */
public class KreirajRacunKontroler {

    private FormaKreirajRacun forma;
    private ModelTabeleStavkaRacuna modelStavke;
    private List<Gledalac> gledaoci;
    private List<Predstava> predstave;

    public KreirajRacunKontroler(FormaKreirajRacun forma) {
        this.forma = forma;
        this.modelStavke = new ModelTabeleStavkaRacuna();
        forma.getTblStavkeRacuna().setModel(modelStavke);
        forma.getjTextFieldDatum().setText(LocalDate.now().toString());
        ucitajListe();
        postaviRadnikaPozorista();
        addActionListeners();
        forma.setVisible(true);
    }

    private void ucitajListe() {
        try {
            gledaoci = Komunikacija.getInstance().vratiListuSviGledalac();
            predstave = Komunikacija.getInstance().vratiListuSviPredstava();

            for (Gledalac g : gledaoci) {
                forma.getjComboBoxGledalac().addItem(g);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(forma, "Greska pri ucitavanju podataka: " + e.getMessage());
        }
    }

    private void postaviRadnikaPozorista() {
        String ime = Coordinator.getInstance().getUlogovani().getIme() + " "
                + Coordinator.getInstance().getUlogovani().getPrezime();
        forma.getjTextFieldRadnik().setText(ime);
    }

    private void addActionListeners() {
        forma.getjButtonDodajStavku().addActionListener(e -> dodajStavku());
        forma.getjButtonDodajRacun().addActionListener(e -> sacuvajRacun());
        forma.getjButtonObrisi().addActionListener(e -> obrisiStavku());
        forma.getjButtonIzmeni().addActionListener(e -> izmeniStavku());
    }

    private void obrisiStavku() {
        int red = forma.getTblStavkeRacuna().getSelectedRow();
        if (red >= 0) {
            modelStavke.obrisiStavku(red);
            izracunajUkupno();
        } else {
            JOptionPane.showMessageDialog(forma, "Izaberite stavku za brisanje.");
        }
    }

    private void dodajStavku() {
        FormaKreirajStavkeRacuna dialog = new FormaKreirajStavkeRacuna(forma, true, predstave);

        if (dialog.getjComboBox1().getItemCount() > 0) {
            Predstava prvaPredstava = dialog.getjComboBox1().getItemAt(0);
            dialog.getTxtOsnovnaCena().setText(String.valueOf(prvaPredstava.getCenaKarte()));
            int kolicina = 1;
            int total = kolicina * prvaPredstava.getCenaKarte();
            dialog.getTxtIznos().setText(String.valueOf(total));
        }

        KreirajStavkaRacunaKontroler dialogController = new KreirajStavkaRacunaKontroler(dialog);
        dialog.setVisible(true);

        StavkaRacuna nova = dialogController.getStavka();
        if (nova != null && nova.getPredstava() != null) {
            Predstava p = nova.getPredstava();

            StavkaRacuna postojecaStavka = null;
            for (StavkaRacuna s : modelStavke.getStavkeRacuna()) {
                if (s.getPredstava().getIdPredstave() == p.getIdPredstave()) {
                    postojecaStavka = s;
                    break;
                }
            }

            if (postojecaStavka != null) {
                int novaKolicina = postojecaStavka.getKolicina() + nova.getKolicina();
                postojecaStavka.setKolicina(novaKolicina);
                postojecaStavka.setIznos(novaKolicina * postojecaStavka.getOsnovnaCena());
                modelStavke.fireTableDataChanged();
            } else {
                nova.setRbStavke(modelStavke.getRowCount() + 1);
                modelStavke.dodajStavku(nova);
            }

            izracunajUkupno();
        }
        dialog.dispose();
    }

    private void izracunajUkupno() {
        int ukupno = 0;
        for (StavkaRacuna s : modelStavke.getStavkeRacuna()) {
            ukupno += s.getIznos();
        }
        forma.getjTextFieldUkupanIznos().setText(String.valueOf(ukupno));
    }

    private void izmeniStavku() {
        int red = forma.getTblStavkeRacuna().getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(forma, "Izaberite stavku za izmenu.");
            return;
        }
        StavkaRacuna stara = modelStavke.getStavkeRacuna().get(red);
        FormaKreirajStavkeRacuna dialog = new FormaKreirajStavkeRacuna(forma, true, predstave);

        dialog.getTxtKolicina().setText(String.valueOf(stara.getKolicina()));
        dialog.getjComboBox1().setSelectedItem(stara.getPredstava());

        Predstava selected = (Predstava) dialog.getjComboBox1().getSelectedItem();
        if (selected != null) {
            dialog.getTxtOsnovnaCena().setText(String.valueOf(selected.getCenaKarte()));
            int kolicina = Integer.parseInt(dialog.getTxtKolicina().getText().trim());
            int total = kolicina * selected.getCenaKarte();
            dialog.getTxtIznos().setText(String.valueOf(total));
        }

        KreirajStavkaRacunaKontroler dialogController = new KreirajStavkaRacunaKontroler(dialog);
        dialog.setVisible(true);

        StavkaRacuna izmenjena = dialogController.getStavka();
        if (izmenjena != null && izmenjena.getPredstava() != null) {
            Predstava p = izmenjena.getPredstava();

            StavkaRacuna postojecaStavka = null;
            for (StavkaRacuna s : modelStavke.getStavkeRacuna()) {
                if (s == stara) {
                    continue;
                }
                if (s.getPredstava().getIdPredstave() == p.getIdPredstave()) {
                    postojecaStavka = s;
                    break;
                }
            }

            if (postojecaStavka != null) {
                int novaKolicina = postojecaStavka.getKolicina() + izmenjena.getKolicina();
                postojecaStavka.setKolicina(novaKolicina);
                postojecaStavka.setIznos(novaKolicina * postojecaStavka.getOsnovnaCena());

                modelStavke.getStavkeRacuna().remove(red);
                modelStavke.fireTableDataChanged();
            } else {
                izmenjena.setRbStavke(stara.getRbStavke());
                modelStavke.getStavkeRacuna().set(red, izmenjena);
                modelStavke.fireTableDataChanged();
            }

            izracunajUkupno();
        }
        dialog.dispose();
    }

    private void sacuvajRacun() {
        try {
            if (modelStavke.getRowCount() == 0) {
                JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun. Morate dodati makar jednu stavku racuna.");
                return;
            }

            Gledalac g = (Gledalac) forma.getjComboBoxGledalac().getSelectedItem();
            if (g == null) {
                JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun. Izaberite gledaoca.");
                return;
            }

            LocalDate datum;
            try {
                datum = LocalDate.parse(forma.getjTextFieldDatum().getText().trim());
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun. Datum nije u formatu (YYYY-MM-DD).");
                return;
            }

            Racun racun = new Racun();
            racun.setDatum(datum);

            try {
                racun.setUkupanIznos(Integer.parseInt(forma.getjTextFieldUkupanIznos().getText().trim()));
            } catch (Exception e) {
                racun.setUkupanIznos(Integer.parseInt(forma.getjTextFieldUkupanIznos().getText().trim()));
            }

            racun.setIdRadnika(Coordinator.getInstance().getUlogovani().getIdRadnika());
            racun.setIdGledaoca(g.getIdGledaoca());

            racun.setStavkeRacuna(modelStavke.getStavkeRacuna());

            boolean uspeh = Komunikacija.getInstance().kreirajRacun(racun);
            if (uspeh) {
                JOptionPane.showMessageDialog(forma, "Sistem je zapamtio racun.");
                forma.dispose();
            } else {
                JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun. Ukupan iznos mora biti broj.");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti racun: " + e.getMessage());
        }
    }

    public void otvoriFormu() {
        forma.setVisible(true);
    }
}
