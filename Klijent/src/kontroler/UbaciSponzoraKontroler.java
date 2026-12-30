/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import domen.Sponzor;
import domen.TipSponzora;
import forme.FormaUbaciSponzora;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author danka
 */
public class UbaciSponzoraKontroler {

    private final FormaUbaciSponzora forma;

    public UbaciSponzoraKontroler(FormaUbaciSponzora forma) {
        this.forma = forma;
        AddActionListener();
    }

    private void AddActionListener() {
        forma.getjButton1().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Sponzor k = new Sponzor();
                    k.setNaziv(forma.getTxtNaziv().getText());
                    k.setTip((TipSponzora) forma.getCmbTip().getSelectedItem());
                    k.setKontaktTelefon(forma.getTxtKontaktTelefon().getText());

                    boolean odgovor = Komunikacija.getInstance().ubaciSponzor(k);
                    if (odgovor) {
                        JOptionPane.showMessageDialog(forma, "Sistem je zapamtio sponzora.");
                        forma.dispose();
                    } else {
                        JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti sponzora.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti sponzora.");
                }
            }
        });
    }

    public void otvoriFormu() {
        forma.setVisible(true);
    }
}
