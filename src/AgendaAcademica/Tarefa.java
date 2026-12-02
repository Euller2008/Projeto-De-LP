package AgendaAcademica;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

    public abstract class Tarefa {
        private String titulo;
        private LocalDate dataEntrega;
        private boolean concluida;

        public Tarefa() {
        }

        public Tarefa(String titulo, LocalDate dataEntrega) {
            this.titulo = titulo;
            this.dataEntrega = dataEntrega;
            this.concluida = false;
        }

        public abstract String getTipo();

        public long getDiasRestantes() {
            return ChronoUnit.DAYS.between(LocalDate.now(), dataEntrega);
        }

        public String getTitulo() { return titulo; }
        public void setTitulo(String titulo) { this.titulo = titulo; }

        public LocalDate getDataEntrega() { return dataEntrega; }
        public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }

        public boolean isConcluida() { return concluida; }
        public void setConcluida(boolean concluida) { this.concluida = concluida; }
    }

