package AgendaAcademica;

import java.util.List;
import java.io.IOException;
import java.time.LocalDate;

public interface AtividadeService {
    void cadastrar(Atividades atividade) throws AtividadeDuplicadaException;
    List<Atividades> listarTodas();
    List<Atividades> listarPendentes();
    List<Atividades> listarOrdenadasPorData();
    Atividades buscarPorTitulo(String titulo) throws AtividadeNaoEncontradaException;
    void marcarComoConcluida(String titulo) throws AtividadeNaoEncontradaException;
    void remover(String titulo) throws AtividadeNaoEncontradaException;
    void editar(String titulo, String novaMateria, LocalDate novaData)
            throws AtividadeNaoEncontradaException, AtividadeDuplicadaException;
    void salvarEmArquivo(String caminho) throws IOException;
    void carregarDeArquivo(String caminho) throws IOException;
}
