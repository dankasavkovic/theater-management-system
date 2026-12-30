/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.Gledalac;
import domen.Predstava;
import domen.Racun;
import domen.RacunPretraga;
import domen.RadnikPozorista;
import forme.FormaPretragaRacuna;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import modeli.ModelTabeleRacun;

/**
 *
 * @author danka
 */
public class PretragaRacunaKontroler {
    private FormaPretragaRacuna forma;
    private ModelTabeleRacun model;
    private List<Gledalac> gledaoci;
    private List<Predstava> predstave;

    public PretragaRacunaKontroler(FormaPretragaRacuna forma) {
        this.forma = forma;
        this.model = new ModelTabeleRacun();
        forma.getjTableRacuni().setModel(model);
        ucitajGledaoceIPredstave();
        addActionListeners();
        forma.setVisible(true);
    }

    private void ucitajGledaoceIPredstave() {
        try {
            forma.getjComboBoxGledalac().addItem(null);
            forma.getjComboBoxPredstava().addItem(null);
            gledaoci = Komunikacija.getInstance().vratiListuSviGledalac();
            predstave = Komunikacija.getInstance().vratiListuSviPredstava();
            for (Gledalac r : gledaoci) {
                forma.getjComboBoxGledalac().addItem(r);
            }
            for (Predstava p : predstave) {
                forma.getjComboBoxPredstava().addItem(p);
            }
            model.setGledaoci(gledaoci);
            model.setRadnikIme(Coordinator.getInstance().getUlogovani().toString());
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(forma, "Greska prilikom ucitavanja.");
        }
    }
    private void addActionListeners() {
        forma.getjButtonPronadji().addActionListener(e -> pretrazi());
        forma.getjButtonIzmeniRacun().addActionListener(e -> prikaziIzmene());
        forma.getjButtonPrikaziDetalje().addActionListener(e -> prikaziRacun());
    }

    private void pretrazi() {
        try {
            RacunPretraga kriterijum = new RacunPretraga();
            Gledalac g = (Gledalac) forma.getjComboBoxGledalac().getSelectedItem();
            if (g != null) kriterijum.setGledalacId(g.getIdGledaoca());
            Predstava p = (Predstava) forma.getjComboBoxPredstava().getSelectedItem();
            if (p != null) kriterijum.setPredstavaId(p.getIdPredstave());

            String datumOd = forma.getjTextFieldDatumOd().getText().trim();
            if (!datumOd.isEmpty()) kriterijum.setDatumOd(LocalDate.parse(datumOd));
            String datumDo = forma.getjTextFieldDatumDo().getText().trim();
            if (!datumDo.isEmpty()) kriterijum.setDatumDo(LocalDate.parse(datumDo));

            String iznosOd = forma.getjTextFieldIznosOd().getText().trim();
            if (!iznosOd.isEmpty()) kriterijum.setIznosOd(Double.valueOf(iznosOd));
            String iznosDo = forma.getjTextFieldIznosDo().getText().trim();
            if (!iznosDo.isEmpty()) kriterijum.setIznosDo(Double.valueOf(iznosDo));

            kriterijum.setRadnikId(Coordinator.getInstance().getUlogovani().getIdRadnika());

            List<Racun> rezultat = Komunikacija.getInstance().vratiListuRacun(kriterijum);
            if (rezultat.isEmpty()) {
                JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun po zadatim kriterijumima.");
            } else {
                JOptionPane.showMessageDialog(forma, "Sistem je pronasao racun po zadatim kriterijumima.");
            }
            model.setRacuni(rezultat);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun po zadatim kriterijumima.");
        }
    }
    private void prikaziIzmene() {
        int red = forma.getjTableRacuni().getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun. Selektujte red!");
            return;
        }
        int idRacun = model.getRacuni().get(red).getIdRacuna();
        try {
            Racun racun = Komunikacija.getInstance().pretraziRacun(idRacun);
            JOptionPane.showMessageDialog(forma, "Sistem je pronasao racun.");
            Coordinator.getInstance().otvoriIzmeniRacunForma(racun);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun.");
        }
    }
    public void otvoriFormu() {
        forma.setVisible(true);
    }

    private void prikaziRacun() {
        int red = forma.getjTableRacuni().getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun po zadatim kriterijumima.");
            return;
        }
        int idRacun = model.getRacuni().get(red).getIdRacuna();
        try {
            Racun racun = Komunikacija.getInstance().pretraziRacun(idRacun);
            JOptionPane.showMessageDialog(forma, "Sistem je pronasao racun.");
            Coordinator.getInstance().otvoriPrikaziRacunForma(racun);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(forma, "Sistem ne moze da pronadje racun.");
            //e.printStackTrace();
        }
    }
    public void osveziPretragu() {
        pretrazi();  
    }
}
