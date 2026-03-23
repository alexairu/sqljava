package model;

import java.sql.*;
import java.util.*;

public class CamisaDAO {

    public static List<Camisa> listar() {
        List<Camisa> lista = new ArrayList<>();

        try {
            Connection con = Conexao.conectar();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM camisa");

            while (rs.next()) {
                lista.add(new Camisa(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getInt("ano"),
                    rs.getInt("partidas"),
                    rs.getInt("vitorias"),
                    rs.getInt("derrotas"),
                    rs.getInt("gols_pro"),
                    rs.getInt("gols_contra")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}