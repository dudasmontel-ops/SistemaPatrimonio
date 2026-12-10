public class TesteBanco {

    public static void main(String[] args) {

        try {
            BancoDados.criarTabela();

        } catch (Exception erro) {
            System.out.println("Erro ao criar tabela: " + erro.getMessage());
        }
    }
}