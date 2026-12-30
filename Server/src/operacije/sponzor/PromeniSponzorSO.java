/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.sponzor;

import domen.Sponzor;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author danka
 */
public class PromeniSponzorSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if (!(param instanceof Sponzor)) {
            throw new Exception("Parametar mora biti Sponzor");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Sponzor sponzor = (Sponzor) param;
        broker.edit(sponzor);
    }

}
