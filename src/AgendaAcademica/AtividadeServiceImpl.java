package AgendaAcademica;

import java.util.ArrayList;
import java.util.List;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class AtividadeServiceImpl implements AtividadeService {
    private final List<Atividades> atividades = new ArrayList<>();

    @Override
    public void cadastrar(Atividades atividade) throws AtividadeDuplicadaException {
        if (atividades.contains(atividade)) {
            throw new AtividadeDuplicadaException("Essa atividade já está cadastrada: " + atividade.getTitulo());
        }
        atividades.add(atividade);
    }

    @Override
    public List<Atividades> listarTodas() {
        return new ArrayList<>(atividades);
    }

    @Override
    public List<Atividades> listarPendentes() {
        List<Atividades> pendentes = new ArrayList<>();
        for (Atividades a : atividades) {
            if (!a.isConcluida()) {
                pendentes.add(a);
            }
        }
        return pendentes;
    }

    @Override
    public Atividades buscarPorTitulo(String titulo) throws AtividadeNaoEncontradaException {
        for (Atividades a : atividades) {
            if (a.getTitulo().equalsIgnoreCase(titulo)) {
                return a;
            }
        }
        throw new AtividadeNaoEncontradaException("Atividade não encontrada: " + titulo);
    }

    @Override
    public void marcarComoConcluida(String titulo) throws AtividadeNaoEncontradaException {
        Atividades atividade = buscarPorTitulo(titulo);
        atividade.setConcluida(true);
    }

    @Override
    public void remover(String titulo) throws AtividadeNaoEncontradaException {
        Atividades atividade = buscarPorTitulo(titulo);
        atividades.remove(atividade);
    }
    @Override
    public void salvarEmArquivo(String caminho) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho))) {
            for (Atividades a : atividades) {
                writer.write(a.getTitulo().replace(";", ",") + ";"
                        + a.getMateria().replace(";", ",") + ";"
                        + a.getDataEntrega() + ";"
                        + a.isConcluida());
                writer.newLine();
            }
        }
    }

    @Override
    public void carregarDeArquivo(String caminho) throws IOException {
        File arquivo = new File(caminho);
        if (!arquivo.exists()) {
            return; // primeira execução: ainda não há arquivo salvo
        }

        atividades.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                if (linha.isBlank()) {
                    continue;
                }
                String[] partes = linha.split(";");
                if (partes.length != 4) {
                    continue; // linha fora do formato, ignora
                }
                try {
                    Atividades a = new Atividades(partes[0], partes[1], LocalDate.parse(partes[2]));
                    a.setConcluida(Boolean.parseBoolean(partes[3]));
                    atividades.add(a);
                } catch (DateTimeParseException e) {
                    // data inválida na linha, ignora
                }
            }
        }
    }
}
