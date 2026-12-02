package AgendaAcademica;

import java.util.List;
import java.io.IOException;

public interface AtividadeService {
    void cadastrar(Atividades atividade) throws AtividadeDuplicadaException;
    List<Atividades> listarTodas();
    List<Atividades> listarPendentes();
    Atividades buscarPorTitulo(String titulo) throws AtividadeNaoEncontradaException;
    void marcarComoConcluida(String titulo) throws AtividadeNaoEncontradaException;
    void remover(String titulo) throws AtividadeNaoEncontradaException;
    void salvarEmArquivo(String caminho) throws IOException;
    void carregarDeArquivo(String caminho) throws IOException;
}
