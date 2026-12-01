package data;

public enum Periodicidade {
    SEIS_HORAS(6, "6 em 6 horas"),
    OITO_HORAS(8, "8 em 8 horas"),
    DOZE_HORAS(12, "12 em 12 horas");

    private final int horas;
    private final String descricao;

    Periodicidade(int horas, String descricao) {
        this.horas = horas;
        this.descricao = descricao;
    }

    public int getHoras() {
        return horas;
    }

    @Override
    public String toString() {
        return descricao;
    }
}