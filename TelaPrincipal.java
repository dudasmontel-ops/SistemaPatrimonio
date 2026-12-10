

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private final Color AZUL_ESCURO = new Color(30, 45, 75);
    private final Color AZUL = new Color(55, 105, 180);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color BRANCO = Color.WHITE;

    public TelaPrincipal() {

        setTitle("Sistema de Controle de Patrimonio");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // MENU LATERAL
        JPanel menu = new JPanel();
        menu.setBackground(AZUL_ESCURO);
        menu.setPreferredSize(new Dimension(220, 550));
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(BorderFactory.createEmptyBorder(30, 15, 20, 15));

        JLabel nomeSistema = new JLabel("PATRIMONIO");
        nomeSistema.setFont(new Font("Arial", Font.BOLD, 21));
        nomeSistema.setForeground(BRANCO);
        nomeSistema.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Sistema de Controle");
        subtitulo.setForeground(new Color(190, 200, 220));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        menu.add(nomeSistema);
        menu.add(Box.createVerticalStrut(8));
        menu.add(subtitulo);
        menu.add(Box.createVerticalStrut(60));

        JButton btnInicio = criarBotao("Inicio");
        JButton btnCadastrar = criarBotao("Cadastrar");
        JButton btnListar = criarBotao("Consultar");
        JButton btnSair = criarBotao("Sair");

        menu.add(btnInicio);
        menu.add(Box.createVerticalStrut(12));
        menu.add(btnCadastrar);
        menu.add(Box.createVerticalStrut(12));
        menu.add(btnListar);

        menu.add(Box.createVerticalGlue());

        menu.add(btnSair);

        // PAINEL PRINCIPAL
        JPanel conteudo = new JPanel(new BorderLayout(15, 20));
        conteudo.setBackground(FUNDO);
        conteudo.setBorder(
            BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel titulo = new JLabel("Painel Principal");
        titulo.setFont(new Font("Arial", Font.BOLD, 27));
        titulo.setForeground(AZUL_ESCURO);

        JLabel descricao = new JLabel(
            "Bem-vindo ao sistema de controle de patrimonio."
        );
        descricao.setFont(new Font("Arial", Font.PLAIN, 14));
        descricao.setForeground(Color.GRAY);

        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setOpaque(false);
        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(8));
        cabecalho.add(descricao);

        // CARTOES
        JPanel cartoes = new JPanel(new GridLayout(1, 2, 20, 20));
        cartoes.setOpaque(false);

        cartoes.add(criarCartao(
            "CADASTRO",
            "Registre novos bens e equipamentos."
        ));

        cartoes.add(criarCartao(
            "CONSULTA",
            "Visualize e gerencie os patrimonios."
        ));

        JPanel centro = new JPanel(new BorderLayout(15, 25));
        centro.setOpaque(false);
        centro.add(cabecalho, BorderLayout.NORTH);
        centro.add(cartoes, BorderLayout.CENTER);

        JLabel rodape = new JLabel(
            "Sistema de Controle de Patrimonio - 2026"
        );
        rodape.setForeground(Color.GRAY);
        rodape.setHorizontalAlignment(SwingConstants.CENTER);

        conteudo.add(centro, BorderLayout.CENTER);
        conteudo.add(rodape, BorderLayout.SOUTH);

        add(menu, BorderLayout.WEST);
        add(conteudo, BorderLayout.CENTER);

        // ACOES DOS BOTOES
        btnInicio.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                this,
                "Voce ja esta na tela inicial!"
            );
        });

        btnCadastrar.addActionListener(e ->
            new TelaCadastro().setVisible(true)
        );

        btnListar.addActionListener(e ->
            new TelaListagem().setVisible(true)
        );

        btnSair.addActionListener(e -> dispose());
    }

    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto);

        botao.setMaximumSize(new Dimension(190, 42));
        botao.setPreferredSize(new Dimension(190, 42));
        botao.setBackground(AZUL_ESCURO);
        botao.setForeground(BRANCO);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setFocusPainted(false);
        botao.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(75, 90, 120)
                ),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)
            )
        );
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    private JPanel criarCartao(String titulo, String texto) {

        JPanel cartao = new JPanel();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBackground(BRANCO);
        cartao.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(225, 230, 238)
                ),
                BorderFactory.createEmptyBorder(25, 20, 25, 20)
            )
        );

        JLabel nome = new JLabel(titulo);
        nome.setFont(new Font("Arial", Font.BOLD, 18));
        nome.setForeground(AZUL);

        JLabel descricao = new JLabel(
            "<html><body style='width:180px'>" +
            texto +
            "</body></html>"
        );

        descricao.setFont(new Font("Arial", Font.PLAIN, 13));
        descricao.setForeground(Color.DARK_GRAY);

        cartao.add(nome);
        cartao.add(Box.createVerticalStrut(15));
        cartao.add(descricao);

        return cartao;
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}
