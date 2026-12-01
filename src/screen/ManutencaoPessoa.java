package screen;

import data.Pessoa;
import data.Sexo;
import utils.SistemaMedicamentos;

import javax.swing.*;

public class ManutencaoPessoa extends JDialog {

    private final Operacao operacao;
    private Pessoa pessoa;

    private JLabel nomeLabel = new JLabel("Nome:");
    private JLabel emailLabel = new JLabel("E-mail:");
    private JLabel idadeLabel = new JLabel("Idade:");
    private JLabel sexoLabel = new JLabel("Sexo:");

    private JTextField nomeText = new JTextField();
    private JTextField emailText = new JTextField();
    private JTextField idadeText = new JTextField();
    private JComboBox<Sexo> sexoCombo = new JComboBox<>(Sexo.values());

    private JButton salvarButton = new JButton("Salvar");
    private JButton cancelarButton = new JButton("Cancelar");

    public ManutencaoPessoa(JFrame parent, Operacao operacao, Pessoa pessoa) {
        super(parent);
        this.operacao = operacao;
        this.pessoa = (pessoa != null) ? pessoa : new Pessoa();
        initialize();
        preencheCampos();
        setVisible(true);
    }

    private void initialize() {
        setTitle("Manutenção de Pessoa - " + operacao);
        setSize(450, 300);
        setModal(true);
        setLocationRelativeTo(getParent());
        setResizable(false);
        setLayout(null);

        nomeLabel.setBounds(30, 30, 80, 25);
        nomeText.setBounds(110, 30, 290, 25);

        emailLabel.setBounds(30, 70, 80, 25);
        emailText.setBounds(110, 70, 290, 25);

        idadeLabel.setBounds(30, 110, 80, 25);
        idadeText.setBounds(110, 110, 100, 25);

        sexoLabel.setBounds(30, 150, 80, 25);
        sexoCombo.setBounds(110, 150, 180, 25);

        salvarButton.setBounds(110, 210, 130, 30);
        cancelarButton.setBounds(255, 210, 110, 30);

        salvarButton.addActionListener(e -> salvar());
        cancelarButton.addActionListener(e -> dispose());

        this.add(nomeLabel);
        this.add(nomeText);
        this.add(emailLabel);
        this.add(emailText);
        this.add(idadeLabel);
        this.add(idadeText);
        this.add(sexoLabel);
        this.add(sexoCombo);
        this.add(salvarButton);
        this.add(cancelarButton);
    }

    private void preencheCampos() {
        if (operacao != Operacao.INCLUIR) {
            nomeText.setText(pessoa.getNome());
            emailText.setText(pessoa.getEmail());
            idadeText.setText(String.valueOf(pessoa.getIdade()));
            sexoCombo.setSelectedItem(pessoa.getSexo());
        }

        if (operacao == Operacao.CONSULTAR || operacao == Operacao.EXCLUIR) {
            nomeText.setEnabled(false);
            emailText.setEnabled(false);
            idadeText.setEnabled(false);
            sexoCombo.setEnabled(false);
        }

        if (operacao == Operacao.CONSULTAR) {
            salvarButton.setVisible(false);
        } else if (operacao == Operacao.EXCLUIR) {
            salvarButton.setText("Excluir");
        }
    }

    private void validaCampos() throws Exception {
        String nome = nomeText.getText().trim();
        String email = emailText.getText().trim();
        String idadeStr = idadeText.getText().trim();

        if (nome.isEmpty() || nome.length() > 100) {
            throw new Exception("O nome é obrigatório e deve ter no máximo 100 caracteres.");
        }
        if (email.isEmpty() || !email.contains("@") || !email.contains(".")) {
            throw new Exception("Informe um endereço de e-mail válido.");
        }
        try {
            int idade = Integer.parseInt(idadeStr);
            if (idade <= 0 || idade > 120) {
                throw new Exception("A idade deve ser um número entre 1 e 120.");
            }
        } catch (NumberFormatException e) {
            throw new Exception("A idade deve ser um número inteiro válido.");
        }
    }

    private void salvar() {
        try {
            if (operacao == Operacao.EXCLUIR) {
                SistemaMedicamentos.pessoas.remove(pessoa);
            } else {
                validaCampos();
                pessoa.setNome(nomeText.getText().trim());
                pessoa.setEmail(emailText.getText().trim());
                pessoa.setIdade(Integer.parseInt(idadeText.getText().trim()));
                pessoa.setSexo((Sexo) sexoCombo.getSelectedItem());

                if (operacao == Operacao.INCLUIR) {
                    pessoa.setId(SistemaMedicamentos.proximoIdPessoa());
                    SistemaMedicamentos.pessoas.add(pessoa);
                }
            }
            SistemaMedicamentos.salvarDados();
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        }
    }
}