/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package modeli;

import domen.Gledalac;
import domen.Racun;
import domen.RadnikPozorista;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author danka
 */
public class ModelTabeleRacun extends AbstractTableModel{
    private List<Racun> racuni;
    private List<Gledalac> gledaoci;
    private String radnikIme;
    private String[] kolone = {"Racun ID", "Datum izdavanja", "Ukupan iznos", "Gledalac", "Radnik"};
    private Class[] klase = {int.class, LocalDate.class, int.class, String.class, String.class};

    public ModelTabeleRacun() {
        racuni = new ArrayList<>();
    }

    public void setGledaoci(List<Gledalac> gledaoci) {
        this.gledaoci = gledaoci;
    }

    public void setRadnikIme(String radnikIme) {
        this.radnikIme = radnikIme;
    }

    @Override
    public int getRowCount() {
        return racuni.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Racun r = racuni.get(rowIndex);
        switch (columnIndex) {
            case 0: return r.getIdRacuna();
            case 1: return r.getDatum();
            case 2: return r.getUkupanIznos();
            case 3: 
                if (gledaoci != null) {
                    for (Gledalac g : gledaoci) {
                        if (g.getIdGledaoca()== r.getIdGledaoca()) {
                            return g.toString();
                        }
                    }
                }
                return "Nepoznat gledalac";
            case 4: 
                return radnikIme != null ? radnikIme : "Nepoznat radnik";
            default: return "N/A";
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

    public List<Racun> getRacuni() {
        return racuni;
    }

    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
        fireTableDataChanged();
    }
}
