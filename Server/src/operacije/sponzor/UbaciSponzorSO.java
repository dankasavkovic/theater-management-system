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
public class UbaciSponzorSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Sponzor sponzor = (Sponzor) param;
        broker.add(sponzor);
    }

}
