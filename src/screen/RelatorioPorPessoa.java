package screen;

import data.Pessoa;
import data.UsoMedicamento;
import utils.RelatorioPessoaTableModel;
import utils.SistemaMedicamentos;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class RelatorioPorPessoa extends JFrame {

    private JLabel tituloLabel = new JLabel("Relatório de Medicamentos por Pessoa");
    private JLabel pessoaLabel = new JLabel("Selecione a Pessoa:");
    private JComboBox<Pessoa> pessoaCombo = new JComboBox<>();

    private JTable tabela;
    private JScrollPane scrollPane;
    private RelatorioPessoaTableModel tableModel;

    private JLabel resumoLabel = new JLabel();

    public RelatorioPorPessoa() {
        super();
        initialize();
        filtrarPorPessoaSelecionada();
    }

    private void initialize() {
        setTitle("Relatório por Pessoa");
        setSize(850, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        tituloLabel.setBounds(20, 15, 500, 30);

        pessoaLabel.setBounds(20, 60, 130, 25);
        pessoaCombo.setBounds(150, 60, 320, 25);

        for (Pessoa p : SistemaMedicamentos.pessoas) {
            pessoaCombo.addItem(p);
        }
        pessoaCombo.addActionListener(e -> filtrarPorPessoaSelecionada());

        tableModel = new RelatorioPessoaTableModel();
        tabela = new JTable(tableModel);
        scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 100, 795, 300);

        resumoLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resumoLabel.setBounds(20, 415, 600, 25);

        this.add(tituloLabel);
        this.add(pessoaLabel);
        this.add(pessoaCombo);
        this.add(scrollPane);
        this.add(resumoLabel);

        setVisible(true);
    }

    private void filtrarPorPessoaSelecionada() {
        Pessoa selecionada = (Pessoa) pessoaCombo.getSelectedItem();
        if (selecionada == null) {
            tableModel.setLista(List.of());
            resumoLabel.setText("Nenhuma pessoa cadastrada.");
            return;
        }

        List<UsoMedicamento> filtrados = SistemaMedicamentos.usos.stream()
                .filter(u -> u.getPessoa() != null && u.getPessoa().equals(selecionada))
                .collect(Collectors.toList());

        tableModel.setLista(filtrados);
        resumoLabel.setText(String.format(
                "Paciente: %s   |   Total de medicamentos: %d   |   Total de doses por dia: %d",
                selecionada.getNome(),
                tableModel.getTotalMedicamentos(),
                tableModel.getTotalDosesDia()));
    }
}