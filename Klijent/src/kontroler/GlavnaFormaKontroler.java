/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package kontroler;

import coordinator.Coordinator;
import domen.RadnikPozorista;
import forme.GlavnaForma;

/**
 *
 * @author danka
 */
public class GlavnaFormaKontroler {
    private final GlavnaForma gf;
    
    public GlavnaFormaKontroler(GlavnaForma gf)
    {
        this.gf = gf;
        addActionListeners();
    }

    public void otvoriFormu() {
        RadnikPozorista ulogovan = Coordinator.getInstance().getUlogovani();
        gf.setVisible(true);
        gf.getjLabelUlogovani().setText(ulogovan.getIme()+ " " + ulogovan.getPrezime());
    }

    private void addActionListeners() {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
