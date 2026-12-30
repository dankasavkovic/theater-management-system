/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package domen;

import java.io.Serializable;
import java.time.LocalDate;

/**
 *
 * @author danka
 */
public class RacunPretraga implements Serializable{
    private Integer gledalacId;
    private Integer predstavaId;
    private LocalDate datumOd;
    private LocalDate datumDo;
    private Double iznosOd;
    private Double iznosDo;
    private Integer radnikId;

    public RacunPretraga() {
    }

    public RacunPretraga(Integer gledalacId, Integer predstavaId, LocalDate datumOd, LocalDate datumDo, Double iznosOd, Double iznosDo, Integer radnikId) {
        this.gledalacId = gledalacId;
        this.predstavaId = predstavaId;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.iznosOd = iznosOd;
        this.iznosDo = iznosDo;
        this.radnikId = radnikId;
    }

    public Integer getGledalacId() {
        return gledalacId;
    }

    public void setGledalacId(Integer gledalacId) {
        this.gledalacId = gledalacId;
    }

    public Integer getPredstavaId() {
        return predstavaId;
    }

    public void setPredstavaId(Integer predstavaId) {
        this.predstavaId = predstavaId;
    }

    public LocalDate getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(LocalDate datumOd) {
        this.datumOd = datumOd;
    }

    public LocalDate getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(LocalDate datumDo) {
        this.datumDo = datumDo;
    }

    public Double getIznosOd() {
        return iznosOd;
    }

    public void setIznosOd(Double iznosOd) {
        this.iznosOd = iznosOd;
    }

    public Double getIznosDo() {
        return iznosDo;
    }

    public void setIznosDo(Double iznosDo) {
        this.iznosDo = iznosDo;
    }

    public Integer getRadnikId() {
        return radnikId;
    }

    public void setRadnikId(Integer radnikId) {
        this.radnikId = radnikId;
    }
}
