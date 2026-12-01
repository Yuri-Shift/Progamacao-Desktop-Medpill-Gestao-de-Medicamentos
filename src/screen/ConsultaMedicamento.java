package screen;

import data.Medicamento;
import utils.MedicamentoTableModel;
import utils.SistemaMedicamentos;

import javax.swing.*;

public class ConsultaMedicamento extends JFrame {

    private JTable tabela;
    private JScrollPane scrollPane;
    private MedicamentoTableModel tableModel;

    private JButton btnIncluir = new JButton("Incluir");
    private JButton btnAlterar = new JButton("Alterar");
    private JButton btnExcluir = new JButton("Excluir");
    // private JButton btnConsultar = new JButton("Consultar");

    public ConsultaMedicamento() {
        super();
        initialize();
    }

    private void initialize() {
        setTitle("Consulta de Medicamentos e Horários");
        setSize(800, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        tableModel = new MedicamentoTableModel(SistemaMedicamentos.medicamentos);
        tabela = new JTable(tableModel);
        scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 20, 745, 350);

        btnIncluir.setBounds(20, 390, 110, 30);
        btnAlterar.setBounds(145, 390, 110, 30);
        btnExcluir.setBounds(270, 390, 110, 30);
        // btnConsultar.setBounds(395, 390, 110, 30);

        btnIncluir.addActionListener(e -> abrirManutencao(Operacao.INCLUIR));
        btnAlterar.addActionListener(e -> abrirManutencao(Operacao.ALTERAR));
        btnExcluir.addActionListener(e -> abrirManutencao(Operacao.EXCLUIR));
        // btnConsultar.addActionListener(e -> abrirManutencao(Operacao.CONSULTAR));

        this.add(scrollPane);
        this.add(btnIncluir);
        this.add(btnAlterar);
        this.add(btnExcluir);
        // this.add(btnConsultar);

        setVisible(true);
    }

    private void abrirManutencao(Operacao operacao) {

        Medicamento selecionado = null;
        if (operacao != Operacao.INCLUIR) {
            int linha = tabela.getSelectedRow();
            if (linha == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um medicamento na tabela.", "Atenção",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            selecionado = tableModel.getMedicamento(linha);
        }

        new ManutencaoMedicamento(this, operacao, selecionado);
        tableModel.atualizar();
    }
}