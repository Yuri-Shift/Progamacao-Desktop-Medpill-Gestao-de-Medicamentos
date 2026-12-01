package utils;

import data.Medicamento;
import data.UsoMedicamento;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class RelatorioPessoaTableModel extends AbstractTableModel {

    private final String[] colunas = {
            "Medicamento", "Princípio Ativo", "Dosagem", "Periodicidade", "Horários do Dia"
    };
    private List<UsoMedicamento> lista = new ArrayList<>();

    public void setLista(List<UsoMedicamento> novaLista) {
        this.lista = (novaLista != null) ? novaLista : new ArrayList<>();
        fireTableDataChanged();
    }

    public int getTotalMedicamentos() {
        return lista.size();
    }

    public int getTotalDosesDia() {
        return lista.stream().mapToInt(u -> u.getHorariosDoDia().size()).sum();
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
        Medicamento m = u.getMedicamento();
        return switch (columnIndex) {
            case 0 -> m.getNomeComercial();
            case 1 -> m.getPrincipioAtivo();
            case 2 -> m.getDosagem();
            case 3 -> u.getPeriodicidade();
            case 4 -> u.getHorariosFormatados();
            default -> null;
        };
    }
}