

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class TelaCadastro extends JFrame {

    private final Color AZUL = new Color(55, 105, 180);
    private final Color ESCURO = new Color(30, 45, 75);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color BRANCO = Color.WHITE;

    private JTextField txtNome;
    private JTextField txtCategoria;
    private JTextField txtDescricao;
    private JTextField txtLocalizacao;
    private JTextField txtSituacao;
    private JTextField txtValor;

    private PatrimonioDAO dao;

    public TelaCadastro() {

        dao = new PatrimonioDAO();

        setTitle("Cadastrar Patrimonio");
        setSize(600, 570);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(FUNDO);

        // CABECALHO
        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(ESCURO);
        cabecalho.setBorder(
            BorderFactory.createEmptyBorder(22, 30, 22, 30)
        );

        JLabel titulo = new JLabel("Cadastrar Patrimonio");
        titulo.setFont(new Font("Arial", Font.BOLD, 23));
        titulo.setForeground(BRANCO);

        JLabel subtitulo = new JLabel(
            "Preencha os dados do novo bem."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(205, 215, 230));

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(7));
        cabecalho.add(subtitulo);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(6, 2, 12, 15));
        formulario.setBackground(BRANCO);
        formulario.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        txtNome = criarCampo();
        txtCategoria = criarCampo();
        txtDescricao = criarCampo();
        txtLocalizacao = criarCampo();
        txtSituacao = criarCampo();
        txtValor = criarCampo();

        adicionarCampo(formulario, "Nome:", txtNome);
        adicionarCampo(formulario, "Categoria:", txtCategoria);
        adicionarCampo(formulario, "Descricao:", txtDescricao);
        adicionarCampo(formulario, "Localizacao:", txtLocalizacao);
        adicionarCampo(formulario, "Situacao:", txtSituacao);
        adicionarCampo(formulario, "Valor (R$):", txtValor);

        // BOTOES
        JButton btnSalvar = criarBotao("Salvar Patrimonio", AZUL);
        JButton btnLimpar = criarBotao("Limpar Campos", new Color(100, 110, 125));

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 15));
        painelBotoes.setBackground(FUNDO);
        painelBotoes.setBorder(
            BorderFactory.createEmptyBorder(0, 20, 10, 20)
        );

        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnSalvar);

        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(FUNDO);
        centro.setBorder(
            BorderFactory.createEmptyBorder(20, 25, 0, 25)
        );

        centro.add(formulario, BorderLayout.CENTER);

        add(cabecalho, BorderLayout.NORTH);
        add(centro, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> cadastrarPatrimonio());
        btnLimpar.addActionListener(e -> limparCampos());
    }

    private JTextField criarCampo() {

        JTextField campo = new JTextField();

        campo.setFont(new Font("Arial", Font.PLAIN, 14));
        campo.setPreferredSize(new Dimension(200, 35));
        campo.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(215, 222, 232)
                ),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
            )
        );

        return campo;
    }

    private void adicionarCampo(
        JPanel painel, String texto, JTextField campo
    ) {

        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(ESCURO);

        painel.add(label);
        painel.add(campo);
    }

    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(new Font("Arial", Font.BOLD, 13));
        botao.setBackground(cor);
        botao.setForeground(BRANCO);
        botao.setFocusPainted(false);
        botao.setBorder(
            BorderFactory.createEmptyBorder(12, 18, 12, 18)
        );
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return botao;
    }

    private void cadastrarPatrimonio() {

        String nome = txtNome.getText().trim();
        String categoria = txtCategoria.getText().trim();
        String descricao = txtDescricao.getText().trim();
        String localizacao = txtLocalizacao.getText().trim();
        String situacao = txtSituacao.getText().trim();
        String valorTexto = txtValor.getText().trim();

        if (nome.isEmpty() || categoria.isEmpty()
                || localizacao.isEmpty() || situacao.isEmpty()
                || valorTexto.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Preencha todos os campos obrigatorios."
            );
            return;
        }

        double valor;

        try {

            valor = Double.parseDouble(
                valorTexto.replace(",", ".")
            );

            if (!Double.isFinite(valor) || valor <= 0
                    || valor > Float.MAX_VALUE) {

                JOptionPane.showMessageDialog(
                    this,
                    "Digite um valor positivo valido."
                );
                return;
            }

        } catch (NumberFormatException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Digite um valor numerico valido."
            );
            return;
        }

        Patrimonio patrimonio = new Patrimonio(
            nome,
            categoria,
            descricao,
            localizacao,
            situacao,
            (float) valor
        );

        try {

            dao.cadastrar(patrimonio);

            JOptionPane.showMessageDialog(
                this,
                "Patrimonio cadastrado com sucesso!"
            );

            limparCampos();

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao cadastrar: " + erro.getMessage()
            );
        }
    }

    private void limparCampos() {

        txtNome.setText("");
        txtCategoria.setText("");
        txtDescricao.setText("");
        txtLocalizacao.setText("");
        txtSituacao.setText("");
        txtValor.setText("");

        txtNome.requestFocus();
    }
}
