package screen;

import data.Medicamento;
import utils.SistemaMedicamentos;

import javax.swing.*;

public class ManutencaoMedicamento extends JDialog {

    private final Operacao operacao;
    private Medicamento medicamento;

    private JLabel nomeLabel = new JLabel("Nome Comercial:");
    private JLabel principioLabel = new JLabel("Princípio Ativo:");
    private JLabel dosagemLabel = new JLabel("Dosagem:");
    private JLabel similarLabel = new JLabel("Similar (opcional):");

    private JTextField nomeText = new JTextField();
    private JTextField principioText = new JTextField();
    private JTextField dosagemText = new JTextField();
    private JTextField similarText = new JTextField();

    private JButton salvarButton = new JButton("Salvar");
    private JButton cancelarButton = new JButton("Cancelar");

    public ManutencaoMedicamento(JFrame parent, Operacao operacao, Medicamento medicamento) {
        super(parent);
        this.operacao = operacao;
        this.medicamento = (medicamento != null) ? medicamento : new Medicamento();
        initialize();
        preencheCampos();
        setVisible(true);
    }

    private void initialize() {
        setTitle("Manutenção de Medicamento - " + operacao);
        setSize(480, 300);
        setModal(true);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(null);

        nomeLabel.setBounds(30, 30, 120, 25);
        nomeText.setBounds(155, 30, 280, 25);

        principioLabel.setBounds(30, 70, 120, 25);
        principioText.setBounds(155, 70, 280, 25);

        dosagemLabel.setBounds(30, 110, 120, 25);
        dosagemText.setBounds(155, 110, 280, 25);

        similarLabel.setBounds(30, 150, 120, 25);
        similarText.setBounds(155, 150, 280, 25);

        salvarButton.setBounds(155, 210, 130, 30);
        cancelarButton.setBounds(300, 210, 110, 30);

        salvarButton.addActionListener(e -> salvar());
        cancelarButton.addActionListener(e -> dispose());

        this.add(nomeLabel);
        this.add(nomeText);
        this.add(principioLabel);
        this.add(principioText);
        this.add(dosagemLabel);
        this.add(dosagemText);
        this.add(similarLabel);
        this.add(similarText);
        this.add(salvarButton);
        this.add(cancelarButton);
    }

    private void preencheCampos() {
        if (operacao != Operacao.INCLUIR) {
            nomeText.setText(medicamento.getNomeComercial());
            principioText.setText(medicamento.getPrincipioAtivo());
            dosagemText.setText(medicamento.getDosagem());
            similarText.setText(medicamento.getMedicamentoSimilar());
        }

        if (operacao == Operacao.CONSULTAR || operacao == Operacao.EXCLUIR) {
            nomeText.setEnabled(false);
            principioText.setEnabled(false);
            dosagemText.setEnabled(false);
            similarText.setEnabled(false);
        }

        if (operacao == Operacao.CONSULTAR) {
            salvarButton.setVisible(false);
        } else if (operacao == Operacao.EXCLUIR) {
            salvarButton.setText("Excluir");
        }
    }

    private void validaCampos() throws Exception {
        if (nomeText.getText().trim().isEmpty() || nomeText.getText().trim().length() > 100) {
            throw new Exception("O nome comercial é obrigatório (máx. 100 caracteres).");
        }
        if (principioText.getText().trim().isEmpty() || principioText.getText().trim().length() > 100) {
            throw new Exception("O princípio ativo é obrigatório (máx. 100 caracteres).");
        }
        if (dosagemText.getText().trim().isEmpty() || dosagemText.getText().trim().length() > 40) {
            throw new Exception("A dosagem é obrigatória (ex: 500mg).");
        }
        // Medicamento similar é opcional, valida apenas o limite de caracteres se
        // preenchido
        if (similarText.getText().trim().length() > 100) {
            throw new Exception("O medicamento similar deve ter no máximo 100 caracteres.");
        }
    }

    private void salvar() {
        try {
            if (operacao == Operacao.EXCLUIR) {
                SistemaMedicamentos.medicamentos.remove(medicamento);
            } else {
                validaCampos();
                medicamento.setNomeComercial(nomeText.getText().trim());
                medicamento.setPrincipioAtivo(principioText.getText().trim());
                medicamento.setDosagem(dosagemText.getText().trim());
                medicamento.setMedicamentoSimilar(similarText.getText().trim());

                if (operacao == Operacao.INCLUIR) {
                    medicamento.setId(SistemaMedicamentos.proximoIdMedicamento());
                    SistemaMedicamentos.medicamentos.add(medicamento);
                }
            }
            SistemaMedicamentos.salvarDados();
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        }
    }
}