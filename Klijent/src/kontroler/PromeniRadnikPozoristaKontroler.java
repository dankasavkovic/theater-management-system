/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.RadnikPozorista;
import forme.FormaPromeniRadnikaPozorista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author danka
 */
public class PromeniRadnikPozoristaKontroler {
    private FormaPromeniRadnikaPozorista forma;
    private RadnikPozorista r;
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public PromeniRadnikPozoristaKontroler(FormaPromeniRadnikaPozorista forma, RadnikPozorista r){
        this.forma = forma;
        this.r = r;
        addActionListener();
    }

    public void otvoriFormu(){
        forma.getTxtIme().setText(r.getIme());
        forma.getTxtPrezime().setText(r.getPrezime());
        forma.getTxtKorisnickoIme().setText(r.getKorisnickoIme());
        forma.getTxtLozinka().setText(r.getLozinka());
        forma.setVisible(true);
    }

    private void addActionListener(){

        forma.getBtnIzmeni().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    r.setIme(forma.getTxtIme().getText());
                    r.setPrezime(forma.getTxtPrezime().getText());
                    r.setKorisnickoIme(forma.getTxtKorisnickoIme().getText());
                    r.setLozinka(forma.getTxtLozinka().getText());
                    
                    boolean uspesno = Komunikacija.getInstance().promeniRadnikPozorista(r);
                    if(uspesno){
                        JOptionPane.showMessageDialog(forma, "Sistem je zapamtio radnika");
                        Coordinator.getInstance().osveziTabeluKupaca();
                        forma.dispose();
                    }else{
                        JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti radnika.");
                    }
                } catch (Exception ex) {
                        JOptionPane.showMessageDialog(forma, "Sistem ne moze da zapamti radnika.");
                }
            }
        });
    }
}
