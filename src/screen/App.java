package screen;

import utils.SistemaMedicamentos;
import javax.swing.*;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class App extends JFrame {

    private JMenuBar menuBar;
    private JMenu menuCadastros;
    private JMenu menuSistema;
    private JMenu menuRelatorios;
    private JMenuItem itemRelatorioMedicamentos;
    private JMenuItem itemRelatorioPorPessoa;
    private JMenuItem itemPessoas;
    private JMenuItem itemMedicamentos;
    private JMenuItem itemUsos;
    private JMenuItem itemSair;

    // private JLabel saudacaoLabel;
    private JLabel tituloLabel;
    private JLabel alertaTituloLabel;
    private JTextArea alertaArea;
    private JScrollPane alertaScroll;
    private JButton btnAtualizarAlertas;

    public App() {
        super();
        SistemaMedicamentos.carregarDados();
        initialize();
        atualizarAlertas();
    }

    private void initialize() {
        setTitle("Sistema de Controle de Uso de Medicamentos");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);

        // MENU BAR
        menuBar = new JMenuBar();
        menuCadastros = new JMenu("Cadastros");
        menuSistema = new JMenu("Sistema");
        menuRelatorios = new JMenu("Relatórios");

        itemPessoas = new JMenuItem("Pessoas");
        itemPessoas.addActionListener(e -> new ConsultaPessoa());

        itemMedicamentos = new JMenuItem("Medicamentos");
        itemMedicamentos.addActionListener(e -> new ConsultaMedicamento());

        itemUsos = new JMenuItem("Vincular Medicamento à Pessoa");
        itemUsos.addActionListener(e -> new ConsultaUsoMedicamento());

        itemRelatorioMedicamentos = new JMenuItem("Medicamentos em Uso");
        itemRelatorioMedicamentos.addActionListener(e -> new RelatorioMedicamentos());

        itemRelatorioPorPessoa = new JMenuItem("Medicamentos por Pessoa");
        itemRelatorioPorPessoa.addActionListener(e -> new RelatorioPorPessoa());

        itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e -> System.exit(0));

        menuCadastros.add(itemPessoas);
        menuCadastros.add(itemMedicamentos);
        menuCadastros.add(itemUsos);
        menuRelatorios.add(itemRelatorioMedicamentos);
        menuRelatorios.add(itemRelatorioPorPessoa);
        menuSistema.add(itemSair);

        menuBar.add(menuCadastros);
        menuBar.add(menuCadastros);
        menuBar.add(menuRelatorios);
        menuBar.add(menuSistema);
        setJMenuBar(menuBar);

        // SAUDAÇÃO NO CANTO SUPERIOR DIREITO
        // saudacaoLabel = new JLabel("Olá, José", SwingConstants.RIGHT);
        // saudacaoLabel.setFont(new Font("Arial", Font.BOLD, 14));
        // saudacaoLabel.setBounds(580, 15, 190, 25);
        // this.add(saudacaoLabel);

        // TÍTULO PRINCIPAL
        tituloLabel = new JLabel("Controle de Medicamentos", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setBounds(100, 80, 600, 40);
        this.add(tituloLabel);

        // PAINEL DE ALERTAS (PRÓXIMAS 1H30)
        alertaTituloLabel = new JLabel("Próximos medicamentos:");
        alertaTituloLabel.setFont(new Font("Arial", Font.BOLD, 14));
        alertaTituloLabel.setBounds(100, 170, 500, 25);
        this.add(alertaTituloLabel);

        alertaArea = new JTextArea();
        alertaArea.setEditable(false);
        alertaArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        alertaScroll = new JScrollPane(alertaArea);
        alertaScroll.setBounds(100, 200, 600, 230);
        this.add(alertaScroll);

        btnAtualizarAlertas = new JButton("Atualizar Tela Inicial");
        btnAtualizarAlertas.setBounds(540, 445, 160, 30);
        btnAtualizarAlertas.addActionListener(e -> atualizarAlertas());
        this.add(btnAtualizarAlertas);

        setVisible(true);
    }

    private void atualizarAlertas() {
        String horaAtual = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
        List<String> alertas = SistemaMedicamentos.buscarAlertasProximos(90); // 1h30 - 90 minutos

        StringBuilder sb = new StringBuilder();
        sb.append("Horário atual: ").append(horaAtual).append("\n\n");

        if (alertas.isEmpty()) {
            sb.append("Nenhum medicamento agendado para os próximos 90 minutos.");
        } else {
            for (String alerta : alertas) {
                sb.append(alerta).append("\n");
            }
        }
        alertaArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        new App();
    }
}