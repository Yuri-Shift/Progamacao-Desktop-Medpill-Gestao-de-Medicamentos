package screen;

import utils.RelatorioMedicamentoTableModel;
import utils.SistemaMedicamentos;

import javax.swing.*;
import java.awt.*;

public class RelatorioMedicamentos extends JFrame {

    private JLabel tituloLabel = new JLabel("Relatório Geral de Medicamentos em Uso");
    private JTable tabela;
    private JScrollPane scrollPane;
    private RelatorioMedicamentoTableModel tableModel;

    private JLabel resumoLabel = new JLabel();

    public RelatorioMedicamentos() {
        super();
        initialize();
    }

    private void initialize() {
        setTitle("Relatório de Medicamentos em Uso");
        setSize(880, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        tituloLabel.setFont(new Font("Arial", Font.BOLD, 18));
        tituloLabel.setBounds(20, 15, 500, 30);

        tableModel = new RelatorioMedicamentoTableModel(SistemaMedicamentos.usos);
        tabela = new JTable(tableModel);
        scrollPane = new JScrollPane(tabela);
        scrollPane.setBounds(20, 55, 825, 320);

        resumoLabel.setFont(new Font("Arial", Font.BOLD, 13));
        resumoLabel.setBounds(20, 390, 550, 25);

        this.add(tituloLabel);
        this.add(scrollPane);
        this.add(resumoLabel);

        setVisible(true);
    }
}