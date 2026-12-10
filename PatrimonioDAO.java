
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PatrimonioDAO {

    // CADASTRAR PATRIMÔNIO
    public void cadastrar(Patrimonio p) throws SQLException {

        String sql = "INSERT INTO patrimonios " +
        "(nome, categoria, descricao, localizacao, situacao, valor) " +
        "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setString(3, p.getDescricao());
            stmt.setString(4, p.getLocalizacao());
            stmt.setString(5, p.getSituacao());
            stmt.setDouble(6, p.getValor());

            stmt.executeUpdate();
        }
    }

    // LISTAR TODOS OS PATRIMÔNIOS
    public ArrayList<Patrimonio> listarTodos() throws SQLException {

        ArrayList<Patrimonio> lista = new ArrayList<>();

        String sql = "SELECT * FROM patrimonios";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Patrimonio p = new Patrimonio(
                    rs.getString("nome"),
                    rs.getString("categoria"),
                    rs.getString("descricao"),
                    rs.getString("localizacao"),
                    rs.getString("situacao"),
                    rs.getDouble("valor")
                );

                p.setId(rs.getInt("id"));

                lista.add(p);
            }
        }

        return lista;
    }

    // ATUALIZAR PATRIMÔNIO
    public void atualizar(Patrimonio p) throws SQLException {

        String sql = "UPDATE patrimonios SET " +
        "nome = ?, categoria = ?, descricao = ?, " +
        "localizacao = ?, situacao = ?, valor = ? " +
        "WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNome());
            stmt.setString(2, p.getCategoria());
            stmt.setString(3, p.getDescricao());
            stmt.setString(4, p.getLocalizacao());
            stmt.setString(5, p.getSituacao());
            stmt.setDouble(6, p.getValor());
            stmt.setInt(7, p.getId());

            stmt.executeUpdate();
        }
    }

    // EXCLUIR PATRIMÔNIO
    public void excluir(int id) throws SQLException {

        String sql = "DELETE FROM patrimonios WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.executeUpdate();
        }
    }
}
