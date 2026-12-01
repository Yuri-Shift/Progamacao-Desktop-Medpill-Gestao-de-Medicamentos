package screen;

import data.Pessoa;
import utils.PessoaTableModel;
import utils.SistemaMedicamentos;

import javax.swing.*;

public class ConsultaPessoa extends JFrame {

    private JTable tabela;
    private JScrollPane scrollPane;
    private PessoaTableModel tableModel;

    private JButton btnIncluir = new JButton("Incluir");
    private JButton btnAlterar = new JButton("Alterar");
    private JButton btnExcluir = new JButton("Excluir");
    private JButton btnConsultar = new JButton("Consultar");

    public ConsultaPessoa() {
        super();
        initialize();
    }

    private void initialize() {
        setTitle("Consulta de Pessoas");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        tableModel = new PessoaTableModel(SistemaMedicamentos.pessoas);
        tabela = new JTable(tableModel);
        scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 20, 645, 320);

        btnIncluir.setBounds(20, 360, 110, 30);
        btnAlterar.setBounds(145, 360, 110, 30);
        btnExcluir.setBounds(270, 360, 110, 30);
        btnConsultar.setBounds(395, 360, 110, 30);

        btnIncluir.addActionListener(e -> abrirManutencao(Operacao.INCLUIR));
        btnAlterar.addActionListener(e -> abrirManutencao(Operacao.ALTERAR));
        btnExcluir.addActionListener(e -> abrirManutencao(Operacao.EXCLUIR));
        btnConsultar.addActionListener(e -> abrirManutencao(Operacao.CONSULTAR));

        this.add(scrollPane);
        this.add(btnIncluir);
        this.add(btnAlterar);
        this.add(btnExcluir);
        this.add(btnConsultar);

        setVisible(true);
    }

    private void abrirManutencao(Operacao operacao) {
        Pessoa selecionada = null;
        if (operacao != Operacao.INCLUIR) {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione uma pessoa na tabela.", "Atenção",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            selecionada = tableModel.getPessoa(linha);
        }

        new ManutencaoPessoa(this, operacao, selecionada);
        tableModel.atualizar();
    }
}