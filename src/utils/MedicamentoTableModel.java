package utils;

import data.Medicamento;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class MedicamentoTableModel extends AbstractTableModel {

    private final String[] colunas = { "ID", "Nome Comercial", "Princípio Ativo", "Dosagem", "Similar" };
    private List<Medicamento> lista;

    public MedicamentoTableModel(List<Medicamento> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        return lista.size();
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
        Medicamento m = lista.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> m.getId();
            case 1 -> m.getNomeComercial();
            case 2 -> m.getPrincipioAtivo();
            case 3 -> m.getDosagem();
            case 4 -> (m.getMedicamentoSimilar() == null || m.getMedicamentoSimilar().isEmpty()) ? "-"
                    : m.getMedicamentoSimilar();
            default -> null;
        };
    }

    public Medicamento getMedicamento(int rowIndex) {
        return lista.get(rowIndex);
    }

    public void atualizar() {
        fireTableDataChanged();
    }
}