
import java.sql.Connection;
import java.sql.Statement;
import java.sql.SQLException;

public class BancoDados {

    public static void criarTabela() throws SQLException {

        String sql = "CREATE TABLE IF NOT EXISTS patrimonios (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                     "nome TEXT NOT NULL, " +
                     "categoria TEXT NOT NULL, " +
                     "descricao TEXT, " +
                     "localizacao TEXT, " +
                     "situacao TEXT NOT NULL, " +
                     "valor REAL NOT NULL" +
                     ")";

        try (Connection conexao = Conexao.conectar();
             Statement comando = conexao.createStatement()) {

            comando.execute(sql);

            System.out.println("Tabela criada com sucesso!");
        }
    }
}
