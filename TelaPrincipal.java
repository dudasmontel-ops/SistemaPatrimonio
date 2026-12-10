
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {

        setTitle("Sistema de Controle de Patrimonio");
        setSize(500, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(4, 1, 10, 10));
        painel.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel titulo = new JLabel(
            "CONTROLE DE PATRIMONIO",
            SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 20));

        JButton btnCadastrar = new JButton("Cadastrar Patrimonio");
        JButton btnListar = new JButton("Listar Patrimonios");
        JButton btnSair = new JButton("Sair");

        painel.add(titulo);
        painel.add(btnCadastrar);
        painel.add(btnListar);
        painel.add(btnSair);

        add(painel);

        btnCadastrar.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Tela de cadastro em desenvolvimento.")
        );

        btnListar.addActionListener(e ->
            JOptionPane.showMessageDialog(this,
                "Tela de consulta em desenvolvimento.")
        );

        btnSair.addActionListener(e -> dispose());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaPrincipal tela = new TelaPrincipal();
            tela.setVisible(true);
        });
    }
}
