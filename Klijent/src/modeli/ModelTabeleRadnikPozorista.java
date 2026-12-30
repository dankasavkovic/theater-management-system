/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modeli;

import domen.RadnikPozorista;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author danka
 */
public class ModelTabeleRadnikPozorista extends AbstractTableModel{
    List<RadnikPozorista> lista = new ArrayList<>();
    String[] listaNaziva = {"ID radnika", "ime", "prezime", "korisnicko ime", "lozinka"};
    Class[] listaKlasa = {int.class, String.class, String.class, String.class, String.class, LocalDate.class};
    public ModelTabeleRadnikPozorista(List<RadnikPozorista> lista)
    {
        this.lista = lista;
    }
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        RadnikPozorista r = lista.get(rowIndex);
        switch(columnIndex)
        {
            case 0:
                return r.getIdRadnika();
            case 1:
                return r.getIme();
            case 2:
                return r.getPrezime();
            case 3:
                return r.getKorisnickoIme();
            case 4:
                return r.getLozinka();
            default:
                return "N/A";
        }
        
    }

    @Override
    public String getColumnName(int column) {
        return listaNaziva[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return listaKlasa[columnIndex];
    }

    public List<RadnikPozorista> getLista() {
        return lista;
    }

    public void setLista(List<RadnikPozorista> lista) {
        this.lista = lista;
    }
}
