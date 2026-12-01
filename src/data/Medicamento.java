package data;

import java.util.Objects;

public class Medicamento {
    private int id;
    private String nomeComercial;
    private String principioAtivo;
    private String dosagem;
    private String medicamentoSimilar; // Opcional

    public Medicamento() {
    }

    public Medicamento(int id, String nomeComercial, String principioAtivo, String dosagem, String medicamentoSimilar) {
        this.id = id;
        this.nomeComercial = nomeComercial;
        this.principioAtivo = principioAtivo;
        this.dosagem = dosagem;
        this.medicamentoSimilar = medicamentoSimilar;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeComercial() {
        return nomeComercial;
    }

    public void setNomeComercial(String nomeComercial) {
        this.nomeComercial = nomeComercial;
    }

    public String getPrincipioAtivo() {
        return principioAtivo;
    }

    public void setPrincipioAtivo(String principioAtivo) {
        this.principioAtivo = principioAtivo;
    }

    public String getDosagem() {
        return dosagem;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public String getMedicamentoSimilar() {
        return medicamentoSimilar;
    }

    public void setMedicamentoSimilar(String medicamentoSimilar) {
        this.medicamentoSimilar = medicamentoSimilar;
    }

    @Override
    public String toString() {
        return nomeComercial + " (" + dosagem + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Medicamento that = (Medicamento) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}