package utils;

import data.UsoMedicamento;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class UsoMedicamentoTableModel extends AbstractTableModel {

    private final String[] colunas = { "ID", "Paciente", "Medicamento", "Início", "Periodicidade", "Horários do Dia" };
    private List<UsoMedicamento> lista;

    public UsoMedicamentoTableModel(List<UsoMedicamento> lista) {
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
        UsoMedicamento u = lista.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> u.getId();
            case 1 -> u.getPessoa().getNome();
            case 2 -> u.getMedicamento().toString();
            case 3 -> u.getHorarioInicio();
            case 4 -> u.getPeriodicidade();
            case 5 -> u.getHorariosFormatados();
            default -> null;
        };
    }

    public UsoMedicamento getUso(int rowIndex) {
        return lista.get(rowIndex);
    }

    public void atualizar() {
        fireTableDataChanged();
    }
}