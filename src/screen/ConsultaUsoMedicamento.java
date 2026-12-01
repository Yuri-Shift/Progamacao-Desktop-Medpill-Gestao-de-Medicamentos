package screen;

import data.UsoMedicamento;
import utils.SistemaMedicamentos;
import utils.UsoMedicamentoTableModel;

import javax.swing.*;

public class ConsultaUsoMedicamento extends JFrame {

    private JTable tabela;
    private JScrollPane scrollPane;
    private UsoMedicamentoTableModel tableModel;

    private JButton btnIncluir = new JButton("Incluir");
    private JButton btnAlterar = new JButton("Alterar");
    private JButton btnExcluir = new JButton("Excluir");
    private JButton btnConsultar = new JButton("Consultar");

    public ConsultaUsoMedicamento() {
        super();
        initialize();
    }

    private void initialize() {
        setTitle("Vínculo de Medicamentos e Horários");
        setSize(820, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        tableModel = new UsoMedicamentoTableModel(SistemaMedicamentos.usos);
        tabela = new JTable(tableModel);
        scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 20, 765, 350);

        btnIncluir.setBounds(20, 390, 110, 30);
        btnAlterar.setBounds(145, 390, 110, 30);
        btnExcluir.setBounds(270, 390, 110, 30);
        btnConsultar.setBounds(395, 390, 110, 30);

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
        if (operacao == Operacao.INCLUIR
                && (SistemaMedicamentos.pessoas.isEmpty() || SistemaMedicamentos.medicamentos.isEmpty())) {
            JOptionPane.showMessageDialog(this, "É necessário ter ao menos uma pessoa e um medicamento cadastrados.",
                    "Atenção", JOptionPane.WARNING_MESSAGE);
            return;
        }

        UsoMedicamento selecionado = null;
        if (operacao != Operacao.INCLUIR) {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um registro na tabela.", "Atenção",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            selecionado = tableModel.getUso(linha);
        }

        new ManutencaoUsoMedicamento(this, operacao, selecionado);
        tableModel.atualizar();
    }
}