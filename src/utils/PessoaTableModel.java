package utils;

import data.Pessoa;
import javax.swing.table.AbstractTableModel;
import java.util.List;

public class PessoaTableModel extends AbstractTableModel {

    private final String[] colunas = { "ID", "Nome", "E-mail", "Idade", "Sexo" };
    private List<Pessoa> lista;

    public PessoaTableModel(List<Pessoa> lista) {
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
        Pessoa p = lista.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> p.getId();
            case 1 -> p.getNome();
            case 2 -> p.getEmail();
            case 3 -> p.getIdade();
            case 4 -> p.getSexo();
            default -> null;
        };
    }

    public Pessoa getPessoa(int rowIndex) {
        return lista.get(rowIndex);
    }

    public void atualizar() {
        fireTableDataChanged();
    }
}