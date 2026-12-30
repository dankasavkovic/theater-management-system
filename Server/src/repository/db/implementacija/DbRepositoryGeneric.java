/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.implementacija;

import domen.OpstiDomenskiObjekat;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import repository.db.DbConnection;
import repository.db.DbRepository;

/**
 *
 * @author danka
 */
public class DbRepositoryGeneric implements DbRepository<OpstiDomenskiObjekat> {

    @Override
    public void add(OpstiDomenskiObjekat param) throws Exception {
        String upit = "INSERT INTO " + param.vratiNazivTabele()
                + " (" + param.vratiKoloneZaUbacivanje() + ") VALUES ("
                + param.vratiVrednostiZaUbacivanje() + ")";
        System.out.println(upit);
        Statement st = DbConnection.getInstance().getConnection().createStatement();
        st.executeUpdate(upit, Statement.RETURN_GENERATED_KEYS);
        ResultSet rs = st.getGeneratedKeys();
        if (rs.next()) {
            int generisaniId = rs.getInt(1);
            param.vratiGenerisaniKljuc(generisaniId);
        }
        rs.close();
        st.close();
    }

    @Override
    public void edit(OpstiDomenskiObjekat param) throws Exception {
        String upit = "UPDATE " + param.vratiNazivTabele() + " SET " + param.vratiVrednostiZaIzmenu() + " WHERE " + param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DbConnection.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    @Override
    public void delete(OpstiDomenskiObjekat param) throws Exception {
        String upit = "DELETE FROM " + param.vratiNazivTabele() + " WHERE " + param.vratiPrimarniKljuc();
        System.out.println(upit);
        Statement st = DbConnection.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.close();
    }

    public List<OpstiDomenskiObjekat> getAll(OpstiDomenskiObjekat param, String uslov) throws SQLException, Exception {
        List<OpstiDomenskiObjekat> lista = new ArrayList<>();;
        String upit = "SELECT * FROM " + param.vratiNazivTabele();
        if (uslov != null) {
            upit += " " + uslov;
        }
        System.out.println(upit);
        Statement st = DbConnection.getInstance().getConnection().createStatement();
        ResultSet rs = st.executeQuery(upit);
        lista = param.vratiListu(rs);
        st.close();
        rs.close();
        return lista;
    }

    @Override
    public OpstiDomenskiObjekat get(OpstiDomenskiObjekat parametar, String uslov) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
