package PrimerTrimestre.Examen;

import java.sql.*;
import java.util.List;
import java.util.ArrayList;


public class AnimaisDAO {
    public boolean insertar(Animais animais) {
        String sql = "INSERT INTO animais (nome, especie, cantidade) VALUES (?, ?, ?)";

        try (Connection conn = Conexion.conexionBase()) {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, animais.getNome());
            ps.setString(2, animais.getEspecie());
            ps.setInt(3, animais.getCantidade());

            int filaAdectadas = ps.executeUpdate();
            return filaAdectadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al insertar animal: " + e.getMessage());
            return false;
        }

    }

    public List<Animais> leerTodo() {
        List<Animais> animais = new ArrayList<>();
        String sql = "SELECT * FROM animais";

        try (Connection conn = Conexion.conexionBase()) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);{
                while (rs.next()) {
                    Animais a = new Animais();
                    a.setId(rs.getInt("id"));
                    a.setNome(rs.getString("nome"));
                    a.setEspecie(rs.getString("especie"));
                    a.setCantidade(rs.getInt("cantidade"));
                    //animais.add(a);

                }
            }
        } catch (SQLException e) {
            System.out.println("Error al leer todos os animais: " + e.getMessage());
        }
        return animais;
    }

    public boolean actualizar(Animais animais){
        String sql = "UPDATE animais SET nome = ?, especie = ?, cantidade = ? WHERE id = ?";

        try (Connection conn = Conexion.conexionBase()) {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, animais.getNome());
            ps.setString(2, animais.getEspecie());
            ps.setInt(3, animais.getCantidade());
            ps.setInt(4, animais.getId());

            int filaAdectadas = ps.executeUpdate();
            return filaAdectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar animal: " + e.getMessage());
            return false;
        }
    }

    public List<Animais> leerPorNomes(List<String> nomes) {
        List<Animais> animaisFiltrados = new ArrayList<>();
        if (nomes.isEmpty()) return animaisFiltrados;

        StringBuilder sql = new StringBuilder("SELECT * FROM animais WHERE nome IN (");
        for (int i = 0; i < nomes.size(); i++) {
            sql.append("?");
            if (i < nomes.size() - 1) sql.append(",");
        }
        sql.append(")");

        try (Connection conn = Conexion.conexionBase()) {
            PreparedStatement ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < nomes.size(); i++) {
                ps.setString(i + 1, nomes.get(i));
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Animais a = new Animais();
                a.setId(rs.getInt("id"));
                a.setNome(rs.getString("nome"));
                a.setEspecie(rs.getString("especie"));
                a.setCantidade(rs.getInt("cantidade"));
                //animaisFiltrados.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Error al leer animais por nome: " + e.getMessage());
        }
        return animaisFiltrados;
    }
}