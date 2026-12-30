/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modeli;

import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author danka
 */
public class ModelTabeleStavkaRacuna extends AbstractTableModel{
    private List<StavkaRacuna> stavkeRacuna;
    private String[] kolone = {"redni broj","osnovna cena","kolicina", "iznos", "predstava"};
    private Class[] klase = {int.class, int.class, int.class, int.class, String.class};
    public ModelTabeleStavkaRacuna()
    {
        stavkeRacuna = new ArrayList<>();
    }
    
    @Override
    public int getRowCount() {
        return stavkeRacuna.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna sr = stavkeRacuna.get(rowIndex);
        switch (columnIndex) {
            case 0: 
                return sr.getRbStavke();
            case 1: 
                return sr.getOsnovnaCena();
            case 2: 
                return sr.getKolicina();
            case 3: 
                return sr.getIznos();
            case 4: 
                return sr.getPredstava().toString();
            default: 
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return klase[columnIndex];
    }

    public List<StavkaRacuna> getStavkeRacuna() {
        return stavkeRacuna;
    }

    public void setStavkeRacuna(List<StavkaRacuna> stavkeRacuna) {
        this.stavkeRacuna = stavkeRacuna;
    }

    public void dodajStavku(StavkaRacuna stavka) {
        stavkeRacuna.add(stavka);
        fireTableRowsInserted(stavkeRacuna.size() - 1, stavkeRacuna.size() - 1);
    }

    public void obrisiStavku(int row) {
        if (row >= 0 && row < stavkeRacuna.size()) {
            stavkeRacuna.remove(row);
            for (int i = 0; i < stavkeRacuna.size(); i++) {
                stavkeRacuna.get(i).setRbStavke(i + 1);
            }
            fireTableDataChanged();
        }
    }
}
