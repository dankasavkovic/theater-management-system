/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.RadnikPozorista;
import forme.LogInForma;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author danka
 */
public class LoginKontroler {
    private final LogInForma lf;

    public LoginKontroler(LogInForma lf) {
        this.lf = lf;
        addActionListeners();
    }

    private void addActionListeners() {
        lf.loginAddActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                prijava(e);   
            }
            private void prijava(ActionEvent e)
            {
                try {
                    String username = lf.getTxtKorisnickoIme().getText().trim();
                    String password = String.valueOf(lf.getPspLozinka().getPassword());
                    
                    Komunikacija.getInstance().konekcija();
                    RadnikPozorista p = Komunikacija.getInstance().prijaviRadnikPozorista(username, password);
                    
                    if (p == null) {
                        JOptionPane.showMessageDialog(lf, "Korisnicko ime i lozinka nisu ispravni.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    } else {
                        Coordinator.getInstance().setUlogovani(p);
                        JOptionPane.showMessageDialog(lf, "Korisnicko ime i lozinka su ispravni.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                        Coordinator.getInstance().otvoriGlavnuFormu();
                        lf.dispose();
                    }
                } catch (HeadlessException ex) {
                    JOptionPane.showMessageDialog(lf, "Ne moze da se otvori glavna forma.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
        );
        
    }

    public void otvoriFormu() {
        lf.setVisible(true);
    }
}
