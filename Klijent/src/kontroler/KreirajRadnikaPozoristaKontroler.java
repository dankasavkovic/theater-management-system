/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.RadnikPozorista;
import forme.FormaKreirajRadnikaPozorista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author danka
 */
public class KreirajRadnikaPozoristaKontroler {
    private FormaKreirajRadnikaPozorista forma;
    public KreirajRadnikaPozoristaKontroler(FormaKreirajRadnikaPozorista forma){
        this.forma = forma;
        addActionListener();
    }

    public void otvoriFormu(){
        forma.setVisible(true);
    }

    private void addActionListener(){

        forma.getjButtonSacuvaj().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    RadnikPozorista fl = new RadnikPozorista();
                    fl.setIme(forma.getjTextFieldIme().getText());
                    fl.setPrezime(forma.getjTextFieldPrezime().getText());
                    fl.setKorisnickoIme(forma.getjTextFieldKorisnickoIme().getText());
                    fl.setLozinka(forma.getjTextFieldLozinka().getText());

                    boolean uspesno = Komunikacija.getInstance().kreirajRadnikPozorista(fl);
                    if(uspesno){
                        JOptionPane.showMessageDialog(forma,
                                "Radnik pozorista je zapamcen!");
                        Coordinator.getInstance().osveziTabeluKupaca();
                        forma.dispose();
                    }else{
                        JOptionPane.showMessageDialog(forma,
                                "Sistem ne moze da zapamti radnika.");
                    }

                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma,"Sistem ne moze da zapamti radnika.");
                }

            }
        });
    }
}
