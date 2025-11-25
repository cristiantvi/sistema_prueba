package Modelo;

import Util.ConexionBD;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RegistroDAO {

    ConexionBD conectar = new ConexionBD();
    Connection con = conectar.conectar();

    public List<String> obtenerHorariosDisponibles() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT hora FROM horarios WHERE id NOT IN (SELECT id_horario FROM grupos)";
        try (
                Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(rs.getString("hora"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean registrarGrupo(Grupos grupo) {
        String sql = "INSERT INTO grupos (nombre_grupo, id_horario) VALUES (?, ?)";

        try (Connection con = new ConexionBD().conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, grupo.getNombre());
            ps.setInt(2, grupo.getId_horario());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int obtenerIdHorarioPorHora(String hora) {
        String sql = "SELECT id FROM horarios WHERE hora = ?";
        try (Connection con = new ConexionBD().conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hora);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1; // Valor inválido si no se encuentra
    }

}
