package kontroler;

import coordinator.Coordinator;
import domen.RadnikPozorista;
import domen.RadnikPozoristaPretraga;
import forme.FormaPretragaRadnikPozorista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import modeli.ModelTabeleRadnikPozorista;

/**
 *
 * @author danka
 */
public class PretragaRadnikPozoristaKontroler {

    private final FormaPretragaRadnikPozorista pr;

    public PretragaRadnikPozoristaKontroler(FormaPretragaRadnikPozorista pr) {
        this.pr = pr;
        addActionListener();
    }

    public void otvoriFormu() {
        ucitajRadnike();
        pr.setVisible(true);
    }

    private void addActionListener() {
        pr.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pr.getTblRadnik().getSelectedRow();

                if (red == -1) {
                    JOptionPane.showMessageDialog(pr,
                            "Sistem ne moze da pronadje radnika. Selektujte red!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean uspesno = false;
                try {
                    ModelTabeleRadnikPozorista mt = (ModelTabeleRadnikPozorista) pr.getTblRadnik().getModel();
                    RadnikPozorista fl = mt.getLista().get(red);

                    uspesno = Komunikacija.getInstance().obrisiRadnikPozorista(fl);
                } catch (Exception ex) {
                    System.getLogger(PretragaRadnikPozoristaKontroler.class.getName())
                            .log(System.Logger.Level.ERROR, (String) null, ex);
                }

                if (uspesno) {
                    JOptionPane.showMessageDialog(pr, "Sistem je obrisao radnika.");
                    ucitajRadnike();
                } else {
                    JOptionPane.showMessageDialog(pr,
                            "Sistem ne moze da obrise radnika.",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        pr.addBtnIzmeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pr.getTblRadnik().getSelectedRow();

                if (red == -1) {
                    JOptionPane.showMessageDialog(pr,
                            "Sistem ne moze da pronadje radnika!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ModelTabeleRadnikPozorista mt = (ModelTabeleRadnikPozorista) pr.getTblRadnik().getModel();
                RadnikPozorista fl = mt.getLista().get(red);

                JOptionPane.showMessageDialog(pr, "Sistem je nasao radnika.");
                Coordinator.getInstance().otvoriIzmenaRadnikPozoristaForma(fl);
            }
        });

        pr.getjButtonPretrazi().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pretrazi();
            }
        });

        pr.getjButtonPrikazi().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int redF = pr.getTblRadnik().getSelectedRow();

                if (redF == -1) {
                    JOptionPane.showMessageDialog(pr,
                            "Sistem ne moze da pronadje radnika!",
                            "GRESKA",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ModelTabeleRadnikPozorista mt = (ModelTabeleRadnikPozorista) pr.getTblRadnik().getModel();
                RadnikPozorista fl = mt.getLista().get(redF);
                JOptionPane.showMessageDialog(pr, "Sistem je pronasao radnika.");
                Coordinator.getInstance().otvoriPrikaziRadnikPozoristaForma(fl);
            }
        });
    }

    private void ucitajRadnike() {
        try {
            List<RadnikPozorista> radnici = Komunikacija.getInstance().vratiListuSviRadnikPozorista();
            ModelTabeleRadnikPozorista mtr = new ModelTabeleRadnikPozorista(radnici);
            pr.getTblRadnik().setModel(mtr);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(pr, "Greska pri ucitavanju radnika");
        }
    }

    private void pretrazi() {
        try {
            String ime = pr.getTxtIme().getText().trim();
            String prezime = pr.getTxtPrezime().getText().trim();
            String korisnickoIme = pr.getTxtKorisnickoIme().getText().trim();

            RadnikPozoristaPretraga kriterijum = new RadnikPozoristaPretraga();
            kriterijum.setIme(ime);
            kriterijum.setPrezime(prezime);
            kriterijum.setKorisnickoIme(korisnickoIme);

            List<RadnikPozorista> radnici = Komunikacija.getInstance().vratiListuRadnikPozorista(kriterijum);
            ModelTabeleRadnikPozorista mtr = new ModelTabeleRadnikPozorista(radnici);
            pr.getTblRadnik().setModel(mtr);

            boolean unetKriterijum = !ime.isEmpty() || !prezime.isEmpty() || !korisnickoIme.isEmpty();

            if (unetKriterijum) {
                if (radnici.isEmpty()) {
                    JOptionPane.showMessageDialog(pr, "Sistem ne moze da pronadje radnike sa zadatim kriterijumima.");
                } else {
                    JOptionPane.showMessageDialog(pr, "Sistem je pronasao radnike sa zadatim kriterijumima.");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(pr, "Sistem ne moze da pronadje radnike sa zadatim kriterijumima. " + e.getMessage());
        }
    }

    public void osveziTabelu() {
        ucitajRadnike();
    }
}