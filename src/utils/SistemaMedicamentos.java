package utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import data.*;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public final class SistemaMedicamentos {

    private static final String ARQUIVO_JSON = "dados_medicamentos.json";
    private static final Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX")
            .setPrettyPrinting()
            .create();

    public static List<Pessoa> pessoas = new ArrayList<>();
    public static List<Medicamento> medicamentos = new ArrayList<>();
    public static List<UsoMedicamento> usos = new ArrayList<>();

    private SistemaMedicamentos() {
    }

    private static class DadosWrapper {
        List<Pessoa> pessoas;
        List<Medicamento> medicamentos;
        List<UsoMedicamento> usos;

        DadosWrapper(List<Pessoa> pessoas, List<Medicamento> medicamentos, List<UsoMedicamento> usos) {
            this.pessoas = pessoas;
            this.medicamentos = medicamentos;
            this.usos = usos;
        }
    }

    public static void carregarDados() {
        File arquivo = new File(ARQUIVO_JSON);
        // if (!arquivo.exists() || arquivo.length() == 0) {
        // popularDados();
        // salvarDados();
        // return;
        // }

        try (FileReader reader = new FileReader(arquivo)) {
            DadosWrapper wrapper = gson.fromJson(reader, DadosWrapper.class);
            if (wrapper != null) {
                pessoas = (wrapper.pessoas != null) ? wrapper.pessoas : new ArrayList<>();
                medicamentos = (wrapper.medicamentos != null) ? wrapper.medicamentos : new ArrayList<>();
                usos = (wrapper.usos != null) ? wrapper.usos : new ArrayList<>();
            }
            // if (pessoas.isEmpty() && medicamentos.isEmpty()) {
            // popularDados();
            // salvarDados();
            // }
        } catch (IOException e) {
            System.err.println("Erro ao carregar JSON: " + e.getMessage());
            // popularDados();
        }
    }

    public static void salvarDados() {
        try (FileWriter writer = new FileWriter(ARQUIVO_JSON)) {
            DadosWrapper wrapper = new DadosWrapper(pessoas, medicamentos, usos);
            gson.toJson(wrapper, writer);
        } catch (IOException e) {
            System.err.println("Erro ao salvar JSON: " + e.getMessage());
        }
    }

    /**
     * Retorna uma lista de mensagens para medicamentos que devem ser tomados nos
     * próximos X minutos.
     */
    public static List<String> buscarAlertasProximos(int TempoVerificar) {
        List<String> alertas = new ArrayList<>();
        LocalTime agora = LocalTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("HH:mm");

        for (UsoMedicamento uso : usos) {
            for (LocalTime horarioDose : uso.getHorariosDoDia()) {
                long diffMinutos = Duration.between(agora, horarioDose).toMinutes();

                // Trata virada de meia-noite (ex: agora 23:00 e dose às 00:00 -> +60 min)
                if (diffMinutos < 0) {
                    diffMinutos += 24 * 60;
                }

                if (diffMinutos >= 0 && diffMinutos <= TempoVerificar) {
                    alertas.add(String.format("• %s — %s (%s) às %s (em %d min)",
                            uso.getPessoa().getNome(),
                            uso.getMedicamento().getNomeComercial(),
                            uso.getMedicamento().getDosagem(),
                            horarioDose.format(fmt),
                            diffMinutos));
                }
            }
        }
        return alertas;
    }

    public static int proximoIdPessoa() {
        return pessoas.stream().mapToInt(Pessoa::getId).max().orElse(0) + 1;
    }

    public static int proximoIdMedicamento() {
        return medicamentos.stream().mapToInt(Medicamento::getId).max().orElse(0) + 1;
    }

    public static int proximoIdUso() {
        return usos.stream().mapToInt(UsoMedicamento::getId).max().orElse(0) + 1;
    }
}