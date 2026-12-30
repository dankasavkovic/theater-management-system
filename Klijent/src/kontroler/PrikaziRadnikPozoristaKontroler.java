/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import domen.RadnikPozorista;
import forme.FormaPrikaziRadnikPozorista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author danka
 */
public class PrikaziRadnikPozoristaKontroler {
    private FormaPrikaziRadnikPozorista forma;
    private RadnikPozorista radnik;

    public PrikaziRadnikPozoristaKontroler(FormaPrikaziRadnikPozorista forma, RadnikPozorista radnik) {
        this.forma = forma;
        this.radnik = radnik;
        dodajAkcije();
        popuniPodatke();
    }

    private void popuniPodatke() {
        forma.getTxtIme().setText(radnik.getIme());
        forma.getTxtPrezime().setText(radnik.getPrezime());
        forma.getTxtKorisnickoIme().setText(radnik.getKorisnickoIme());
        forma.getTxtLozinka().setText(radnik.getLozinka());
    }

    private void dodajAkcije() {
        forma.getBtnSacuvaj().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                forma.dispose();
            }
        });
    }

    public void otvoriFormu() {
        forma.setVisible(true);
    }
}
