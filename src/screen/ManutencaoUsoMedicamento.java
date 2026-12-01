package screen;

import data.Medicamento;
import data.Periodicidade;
import data.Pessoa;
import data.UsoMedicamento;
import utils.SistemaMedicamentos;

import javax.swing.*;

public class ManutencaoUsoMedicamento extends JDialog {

    private final Operacao operacao;
    private UsoMedicamento uso;

    private JLabel pessoaLabel = new JLabel("Paciente:");
    private JLabel medicamentoLabel = new JLabel("Medicamento:");
    private JLabel horarioLabel = new JLabel("Horário Início (HH:mm):");
    private JLabel periodicidadeLabel = new JLabel("Periodicidade:");

    private JComboBox<Pessoa> pessoaCombo = new JComboBox<>();
    private JComboBox<Medicamento> medicamentoCombo = new JComboBox<>();
    private JTextField horarioText = new JTextField();
    private JComboBox<Periodicidade> periodicidadeCombo = new JComboBox<>(Periodicidade.values());

    private JButton salvarButton = new JButton("Salvar");
    private JButton cancelarButton = new JButton("Cancelar");

    public ManutencaoUsoMedicamento(JFrame parent, Operacao operacao, UsoMedicamento uso) {
        super(parent);
        this.operacao = operacao;
        this.uso = (uso != null) ? uso : new UsoMedicamento();
        initialize();
        preencheCampos();
        setVisible(true);
    }

    private void initialize() {
        setTitle("Vincular Medicamento - " + operacao);
        setSize(480, 300);
        setModal(true);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(null);

        for (Pessoa p : SistemaMedicamentos.pessoas) {
            pessoaCombo.addItem(p);
        }
        for (Medicamento m : SistemaMedicamentos.medicamentos) {
            medicamentoCombo.addItem(m);
        }

        pessoaLabel.setBounds(30, 30, 140, 25);
        pessoaCombo.setBounds(175, 30, 260, 25);

        medicamentoLabel.setBounds(30, 70, 140, 25);
        medicamentoCombo.setBounds(175, 70, 260, 25);

        horarioLabel.setBounds(30, 110, 140, 25);
        horarioText.setBounds(175, 110, 100, 25);

        periodicidadeLabel.setBounds(30, 150, 140, 25);
        periodicidadeCombo.setBounds(175, 150, 180, 25);

        salvarButton.setBounds(150, 210, 130, 30);
        cancelarButton.setBounds(295, 210, 110, 30);

        salvarButton.addActionListener(e -> salvar());
        cancelarButton.addActionListener(e -> dispose());

        this.add(pessoaLabel);
        this.add(pessoaCombo);
        this.add(medicamentoLabel);
        this.add(medicamentoCombo);
        this.add(horarioLabel);
        this.add(horarioText);
        this.add(periodicidadeLabel);
        this.add(periodicidadeCombo);
        this.add(salvarButton);
        this.add(cancelarButton);
    }

    private void preencheCampos() {
        if (operacao != Operacao.INCLUIR) {
            pessoaCombo.setSelectedItem(uso.getPessoa());
            medicamentoCombo.setSelectedItem(uso.getMedicamento());
            horarioText.setText(uso.getHorarioInicio());
            periodicidadeCombo.setSelectedItem(uso.getPeriodicidade());
        }

        if (operacao == Operacao.CONSULTAR || operacao == Operacao.EXCLUIR) {
            pessoaCombo.setEnabled(false);
            medicamentoCombo.setEnabled(false);
            horarioText.setEnabled(false);
            periodicidadeCombo.setEnabled(false);
        }

        if (operacao == Operacao.CONSULTAR) {
            salvarButton.setVisible(false);
        } else if (operacao == Operacao.EXCLUIR) {
            salvarButton.setText("Excluir");
        }
    }

    private void validaCampos() throws Exception {
        if (pessoaCombo.getSelectedItem() == null) {
            throw new Exception("Selecione um paciente.");
        }
        if (medicamentoCombo.getSelectedItem() == null) {
            throw new Exception("Selecione um medicamento.");
        }
        if (!horarioText.getText().trim().matches("^([01]\\d|2[0-3]):[0-5]\\d$")) {
            throw new Exception("Informe um horário de início válido no formato HH:mm (ex: 08:00).");
        }
    }

    private void salvar() {
        try {
            if (operacao == Operacao.EXCLUIR) {
                SistemaMedicamentos.usos.remove(uso);
            } else {
                validaCampos();
                uso.setPessoa((Pessoa) pessoaCombo.getSelectedItem());
                uso.setMedicamento((Medicamento) medicamentoCombo.getSelectedItem());
                uso.setHorarioInicio(horarioText.getText().trim());
                uso.setPeriodicidade((Periodicidade) periodicidadeCombo.getSelectedItem());

                if (operacao == Operacao.INCLUIR) {
                    uso.setId(SistemaMedicamentos.proximoIdUso());
                    SistemaMedicamentos.usos.add(uso);
                }
            }
            SistemaMedicamentos.salvarDados();
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        }
    }
}