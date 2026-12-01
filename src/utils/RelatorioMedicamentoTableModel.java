package utils;

import data.Medicamento;
import data.UsoMedicamento;

import javax.swing.table.AbstractTableModel;
import java.util.*;
import java.util.stream.Collectors;

public class RelatorioMedicamentoTableModel extends AbstractTableModel {

    public static class ItemRelatorioMedicamento {
        private final Medicamento medicamento;
        private final int qtdPacientes;
        private final int totalDosesDia;
        private final String nomesPacientes;

        public ItemRelatorioMedicamento(Medicamento medicamento, int qtdPacientes, int totalDosesDia,
                String nomesPacientes) {
            this.medicamento = medicamento;
            this.qtdPacientes = qtdPacientes;
            this.totalDosesDia = totalDosesDia;
            this.nomesPacientes = nomesPacientes;
        }

        public Medicamento getMedicamento() {
            return medicamento;
        }

        public int getQtdPacientes() {
            return qtdPacientes;
        }

        public int getTotalDosesDia() {
            return totalDosesDia;
        }

        public String getNomesPacientes() {
            return nomesPacientes;
        }
    }

    private final String[] colunas = {
            "Medicamento", "Princípio Ativo", "Dosagem", "Similar", "Qtd. Pessoas", "Doses/Dia", "Pacientes"
    };
    private List<ItemRelatorioMedicamento> linhas = new ArrayList<>();

    public RelatorioMedicamentoTableModel(List<UsoMedicamento> usos) {
        carregarDados(usos);
    }

    public void carregarDados(List<UsoMedicamento> usos) {
        Map<Medicamento, List<UsoMedicamento>> agrupado = new LinkedHashMap<>();

        for (UsoMedicamento uso : usos) {
            agrupado.computeIfAbsent(uso.getMedicamento(), k -> new ArrayList<>()).add(uso);
        }

        linhas.clear();
        for (Map.Entry<Medicamento, List<UsoMedicamento>> entry : agrupado.entrySet()) {
            Medicamento med = entry.getKey();
            List<UsoMedicamento> listaUsos = entry.getValue();

            Set<String> pacientesUnicos = listaUsos.stream()
                    .map(u -> u.getPessoa().getNome())
                    .collect(Collectors.toCollection(LinkedHashSet::new));

            int dosesDia = listaUsos.stream()
                    .mapToInt(u -> u.getHorariosDoDia().size())
                    .sum();

            String nomes = String.join(", ", pacientesUnicos);
            linhas.add(new ItemRelatorioMedicamento(med, pacientesUnicos.size(), dosesDia, nomes));
        }

        // Ordena do medicamento mais usado para o menos usado
        linhas.sort((a, b) -> Integer.compare(b.getQtdPacientes(), a.getQtdPacientes()));
        fireTableDataChanged();
    }

    public int getTotalMedicamentosDistintos() {
        return linhas.size();
    }

    public int getTotalDosesDiariasGeral() {
        return linhas.stream().mapToInt(ItemRelatorioMedicamento::getTotalDosesDia).sum();
    }

    @Override
    public int getRowCount() {
        return linhas.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ItemRelatorioMedicamento item = linhas.get(rowIndex);
        Medicamento m = item.getMedicamento();
        return switch (columnIndex) {
            case 0 -> m.getNomeComercial();
            case 1 -> m.getPrincipioAtivo();
            case 2 -> m.getDosagem();
            case 3 -> (m.getMedicamentoSimilar() == null || m.getMedicamentoSimilar().isEmpty()) ? "-"
                    : m.getMedicamentoSimilar();
            case 4 -> item.getQtdPacientes();
            case 5 -> item.getTotalDosesDia();
            case 6 -> item.getNomesPacientes();
            default -> null;
        };
    }
}