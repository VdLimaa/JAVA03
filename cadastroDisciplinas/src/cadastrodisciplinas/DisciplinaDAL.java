/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cadastrodisciplinas;

import java.sql.*;

/**
 *
 * @author unisanta
 */
public class DisciplinaDAL {
     private static Connection con;

    public static void conecta(String _bd)
    {
        Erro.setErro(false);
        try
        {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            con = DriverManager.getConnection("jdbc:ucanaccess://" + _bd);
        }
        catch (Exception e)
        {
            Erro.setErro(e.getMessage());
        }
    }

    public static void desconecta()
    {
        Erro.setErro(false);
        try 
        {
            con.close();
        }
        catch (Exception e)
        {
            Erro.setErro(e.getMessage());
        }
    }

    public static void inseriDisciplina(Disciplina umadisciplina)
    {
        Erro.setErro(false);
        try 
        {
            PreparedStatement st = con.prepareStatement("insert into TabDisciplinas (Código, Nome, CargaHoraria) values (?,?,?)");
            st.setString(1,umadisciplina.getCodigo());
            st.setString(2,umadisciplina.getTitulo());
            st.setString(3,umadisciplina.getCargaH());
            st.executeUpdate();
            st.close();
        }
        catch(Exception e)
        {
            Erro.setErro(e.getMessage());
        }
    }

    public static void consultaDisciplina(Disciplina umadisciplina)
    {
        ResultSet rs;

        try
        {
            PreparedStatement st = con.prepareStatement("SELECT * FROM TabDisciplinas WHERE Código=?");
            st.setString(1,umadisciplina.getCodigo());
            rs = st.executeQuery();
            if (rs.next())
            {
                umadisciplina.setTitulo(rs.getString("Nome"));
                umadisciplina.setCargaH(rs.getString("CargaHoraria"));
            }
            else
            {
                Erro.setErro("Disciplina não localizada.");
                return;
            }
            st.close();
        }
        catch(Exception e)
        {
            Erro.setErro(e.getMessage());
        }
    }
}
