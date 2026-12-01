package data;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class UsoMedicamento {
    private int id;
    private Pessoa pessoa;
    private Medicamento medicamento;
    private String horarioInicio; // Formato HH:mm
    private Periodicidade periodicidade;
    private Date dataCadastro;

    public UsoMedicamento() {
        this.dataCadastro = new Date();
    }

    public UsoMedicamento(int id, Pessoa pessoa, Medicamento medicamento, String horarioInicio,
            Periodicidade periodicidade, Date dataCadastro) {
        this.id = id;
        this.pessoa = pessoa;
        this.medicamento = medicamento;
        this.horarioInicio = horarioInicio;
        this.periodicidade = periodicidade;
        this.dataCadastro = dataCadastro;
    }

    /**
     * Calcula todos os horários do dia com base no horário inicial e na
     * periodicidade.
     */
    public List<LocalTime> getHorariosDoDia() {
        List<LocalTime> horarios = new ArrayList<>();
        if (horarioInicio == null || periodicidade == null)
            return horarios;

        LocalTime inicio = LocalTime.parse(horarioInicio, DateTimeFormatter.ofPattern("HH:mm"));
        int dosesPorDia = 24 / periodicidade.getHoras();

        for (int i = 0; i < dosesPorDia; i++) {
            horarios.add(inicio.plusHours((long) i * periodicidade.getHoras()));
        }
        return horarios;
    }

    public String getHorariosFormatados() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");
        return getHorariosDoDia().stream()
                .map(h -> h.format(fmt))
                .collect(Collectors.joining(" | "));
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public String getHorarioInicio() {
        return horarioInicio;
    }

    public void setHorarioInicio(String horarioInicio) {
        this.horarioInicio = horarioInicio;
    }

    public Periodicidade getPeriodicidade() {
        return periodicidade;
    }

    public void setPeriodicidade(Periodicidade periodicidade) {
        this.periodicidade = periodicidade;
    }

    public Date getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(Date dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}