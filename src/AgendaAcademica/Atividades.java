package AgendaAcademica;

import java.time.LocalDate;
import java.util.Objects;

public class Atividades extends Tarefa {
    private String materia;

    public Atividades() {
        super();
    }

    public Atividades(String titulo, String materia, LocalDate dataEntrega) {
        super(titulo, dataEntrega);
        this.materia = materia;
    }

    @Override
    public String getTipo() {
        return "Atividade acadêmica";
    }

    public String getMateria() { return materia; }
    public void setMateria(String materia) { this.materia = materia; }

    @Override
    public String toString() {
        return getTipo() + "{titulo='" + getTitulo() + "', materia='" + materia +
                "', dataEntrega=" + getDataEntrega() + ", concluida=" + isConcluida() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Atividades that = (Atividades) o;
        return Objects.equals(getTitulo(), that.getTitulo())
                && Objects.equals(materia, that.materia)
                && Objects.equals(getDataEntrega(), that.getDataEntrega());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitulo(), materia, getDataEntrega());
    }
}