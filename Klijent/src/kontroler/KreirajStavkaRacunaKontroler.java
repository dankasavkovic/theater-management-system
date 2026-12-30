package kontroler;

import domen.Predstava;
import domen.StavkaRacuna;
import forme.FormaKreirajStavkeRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

/**
 *
 * @author danka
 */
public class KreirajStavkaRacunaKontroler {

    private FormaKreirajStavkeRacuna forma;
    private StavkaRacuna stavka;

    public KreirajStavkaRacunaKontroler(FormaKreirajStavkeRacuna forma) {
        this.forma = forma;
        addActionListeners();
    }

    private void addActionListeners() {
        forma.getjButton1().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String kolicinaTekst = forma.getTxtKolicina().getText().trim();
                    String cenaTekst = forma.getTxtOsnovnaCena().getText().trim();

                    if (kolicinaTekst.isEmpty() || cenaTekst.isEmpty()) {
                        JOptionPane.showMessageDialog(forma, "Sva polja moraju biti popunjena.");
                        return;
                    }

                    int kolicina = Integer.parseInt(kolicinaTekst);
                    int cena = Integer.parseInt(cenaTekst);

                    if (kolicina <= 0 || cena <= 0) {
                        JOptionPane.showMessageDialog(forma, "Vrednosti kolicine i osnovne cene moraju biti pozitivne.");
                        return;
                    }

                    Predstava p = (Predstava) forma.getjComboBox1().getSelectedItem();
                    if (p == null) {
                        JOptionPane.showMessageDialog(forma, "Izaberite predstavu!");
                        return;
                    }

                    stavka = new StavkaRacuna();
                    stavka.setPredstava(p);
                    stavka.setKolicina(kolicina);
                    stavka.setOsnovnaCena(cena);
                    stavka.setIznos(kolicina * cena);

                    forma.setVisible(false);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(forma, "Kolicina i cena moraju biti ceo broj.");
                }
            }
        });

        forma.getjComboBox1().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Predstava selected = (Predstava) forma.getjComboBox1().getSelectedItem();
                if (selected != null) {
                    forma.getTxtOsnovnaCena().setText(String.valueOf(selected.getCenaKarte()));
                    updateTotal();
                }
            }

            private void updateTotal() {
                try {
                    String kolicinaStr = forma.getTxtKolicina().getText().trim();
                    String cenaStr = forma.getTxtOsnovnaCena().getText().trim();

                    if (!kolicinaStr.isEmpty() && !cenaStr.isEmpty()) {
                        int kolicina = Integer.parseInt(kolicinaStr);
                        int cena = Integer.parseInt(cenaStr);
                        int total = kolicina * cena;
                        forma.getTxtIznos().setText(String.valueOf(total));
                    } else {
                        forma.getTxtIznos().setText("");
                    }
                } catch (NumberFormatException ex) {
                    forma.getTxtIznos().setText(""); 
                }
            }
        });
    }

    public StavkaRacuna getStavka() {
        return stavka;
    }
}