

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;

public class TelaListagem extends JFrame {

    private final Color AZUL = new Color(55, 105, 180);
    private final Color ESCURO = new Color(30, 45, 75);
    private final Color FUNDO = new Color(242, 245, 250);
    private final Color BRANCO = Color.WHITE;

    private JTable tabela;
    private DefaultTableModel modelo;
    private PatrimonioDAO dao;

    public TelaListagem() {

        dao = new PatrimonioDAO();

        setTitle("Consulta de Patrimonios");
        setSize(1000, 550);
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

        JLabel titulo = new JLabel("Consulta de Patrimonios");
        titulo.setFont(new Font("Arial", Font.BOLD, 23));
        titulo.setForeground(BRANCO);

        JLabel subtitulo = new JLabel(
            "Visualize, edite e exclua os bens cadastrados."
        );
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitulo.setForeground(new Color(205, 215, 230));

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(7));
        cabecalho.add(subtitulo);

        // TABELA
        modelo = new DefaultTableModel(
            new Object[]{
                "ID", "Nome", "Categoria",
                "Localizacao", "Situacao", "Valor"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        tabela = new JTable(modelo) {

            @Override
            public Component prepareRenderer(
                javax.swing.table.TableCellRenderer renderer,
                int linha,
                int coluna
            ) {

                Component componente = super.prepareRenderer(
                    renderer, linha, coluna
                );

                if (isRowSelected(linha)) {
                    componente.setBackground(new Color(210, 225, 250));
                } else if (linha % 2 == 0) {
                    componente.setBackground(BRANCO);
                } else {
                    componente.setBackground(new Color(239, 243, 249));
                }

                return componente;
            }
        };

        tabela.setFont(new Font("Arial", Font.PLAIN, 13));
        tabela.setRowHeight(35);
        tabela.setSelectionBackground(new Color(210, 225, 250));
        tabela.setSelectionForeground(ESCURO);
        tabela.setShowGrid(false);
        tabela.setIntercellSpacing(new Dimension(0, 1));
        tabela.setFillsViewportHeight(true);

        tabela.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );
        tabela.getTableHeader().setBackground(ESCURO);
        tabela.getTableHeader().setForeground(BRANCO);
        tabela.getTableHeader().setPreferredSize(
            new Dimension(0, 40)
        );

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(
            BorderFactory.createLineBorder(
                new Color(220, 225, 235)
            )
        );

        JPanel painelTabela = new JPanel(new BorderLayout());
        painelTabela.setBackground(FUNDO);
        painelTabela.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 15, 25)
        );

        painelTabela.add(scroll, BorderLayout.CENTER);

        // BOTOES
        JButton btnAtualizar = criarBotao(
            "Atualizar Lista", new Color(100, 110, 125)
        );

        JButton btnEditar = criarBotao(
            "Editar Patrimonio", AZUL
        );

        JButton btnExcluir = criarBotao(
            "Excluir Patrimonio", new Color(190, 65, 65)
        );

        JPanel painelBotoes = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 12, 15)
        );

        painelBotoes.setBackground(FUNDO);
        painelBotoes.setBorder(
            BorderFactory.createEmptyBorder(0, 20, 10, 20)
        );

        painelBotoes.add(btnAtualizar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        add(cabecalho, BorderLayout.NORTH);
        add(painelTabela, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);

        btnAtualizar.addActionListener(
            e -> carregarPatrimonios()
        );

        btnEditar.addActionListener(
            e -> editarPatrimonio()
        );

        btnExcluir.addActionListener(
            e -> excluirPatrimonio()
        );

        carregarPatrimonios();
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

    private void carregarPatrimonios() {

        modelo.setRowCount(0);

        try {

            ArrayList<Patrimonio> lista = dao.listarTodos();

            for (Patrimonio p : lista) {

                modelo.addRow(new Object[]{
                    p.getId(),
                    p.getNome(),
                    p.getCategoria(),
                    p.getLocalizacao(),
                    p.getSituacao(),
                    String.format("R$ %.2f", p.getValor())
                });
            }

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao carregar patrimonios: " + erro.getMessage()
            );
        }
    }

    private void editarPatrimonio() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecione um patrimonio para editar."
            );
            return;
        }

        int id = (int) modelo.getValueAt(linha, 0);

        try {

            ArrayList<Patrimonio> lista = dao.listarTodos();

            Patrimonio patrimonio = null;

            for (Patrimonio p : lista) {
                if (p.getId() == id) {
                    patrimonio = p;
                    break;
                }
            }

            if (patrimonio == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Patrimonio nao encontrado."
                );
                carregarPatrimonios();
                return;
            }

            JTextField nome = new JTextField(patrimonio.getNome());
            JTextField categoria = new JTextField(patrimonio.getCategoria());
            JTextField descricao = new JTextField(patrimonio.getDescricao());
            JTextField localizacao = new JTextField(patrimonio.getLocalizacao());
            JTextField situacao = new JTextField(patrimonio.getSituacao());
            JTextField valor = new JTextField(
                String.valueOf(patrimonio.getValor())
            );

            Object[] campos = {
                "Nome:", nome,
                "Categoria:", categoria,
                "Descricao:", descricao,
                "Localizacao:", localizacao,
                "Situacao:", situacao,
                "Valor:", valor
            };

            int resultado = JOptionPane.showConfirmDialog(
                this,
                campos,
                "Editar Patrimonio",
                JOptionPane.OK_CANCEL_OPTION
            );

            if (resultado != JOptionPane.OK_OPTION) {
                return;
            }

            if (nome.getText().trim().isEmpty()
                    || categoria.getText().trim().isEmpty()
                    || localizacao.getText().trim().isEmpty()
                    || situacao.getText().trim().isEmpty()
                    || valor.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Preencha todos os campos obrigatorios."
                );
                return;
            }

            double novoValor;

            try {

                novoValor = Double.parseDouble(
                    valor.getText().trim().replace(",", ".")
                );

                if (!Double.isFinite(novoValor)
                        || novoValor <= 0
                        || novoValor > Float.MAX_VALUE) {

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

            patrimonio.setNome(nome.getText().trim());
            patrimonio.setCategoria(categoria.getText().trim());
            patrimonio.setDescricao(descricao.getText().trim());
            patrimonio.setLocalizacao(localizacao.getText().trim());
            patrimonio.setSituacao(situacao.getText().trim());
            patrimonio.setValor((float) novoValor);

            dao.atualizar(patrimonio);

            JOptionPane.showMessageDialog(
                this,
                "Patrimonio atualizado com sucesso!"
            );

            carregarPatrimonios();

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao editar patrimonio: " + erro.getMessage()
            );
        }
    }

    private void excluirPatrimonio() {

        int linha = tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Selecione um patrimonio para excluir."
            );
            return;
        }

        int id = (int) modelo.getValueAt(linha, 0);
        String nome = modelo.getValueAt(linha, 1).toString();

        int confirmacao = JOptionPane.showConfirmDialog(
            this,
            "Deseja realmente excluir o patrimonio " + nome + "?",
            "Confirmar exclusao",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacao != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            dao.excluir(id);

            JOptionPane.showMessageDialog(
                this,
                "Patrimonio excluido com sucesso!"
            );

            carregarPatrimonios();

        } catch (SQLException erro) {

            JOptionPane.showMessageDialog(
                this,
                "Erro ao excluir patrimonio: " + erro.getMessage()
            );
        }
    }
}
