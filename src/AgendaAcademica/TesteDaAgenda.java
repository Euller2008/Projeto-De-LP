package AgendaAcademica;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.io.IOException;

public class TesteDaAgenda {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String ARQUIVO = "atividades.txt";

    public static void main(String[] args) {
        AtividadeService service = new AtividadeServiceImpl();
        Scanner scanner = new Scanner(System.in);
        try {
            service.carregarDeArquivo(ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }
        int opcao;

        do {
            System.out.println("\n=== AGENDA ACADÊMICA ===");
            System.out.println("1 - Cadastrar atividade");
            System.out.println("2 - Listar todas");
            System.out.println("3 - Listar pendentes");
            System.out.println("4 - Buscar por título");
            System.out.println("5 - Marcar como concluída");
            System.out.println("6 - Remover atividade");
            System.out.println("7 - Salvar dados");
            System.out.println("8 - Listar por data de entrega");
            System.out.println("9 - Editar atividade");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            switch (opcao) {
                case 1 -> cadastrar(service, scanner);
                case 2 -> exibir(service.listarTodas());
                case 3 -> exibir(service.listarPendentes());
                case 4 -> buscar(service, scanner);
                case 5 -> concluir(service, scanner);
                case 6 -> remover(service, scanner);
                case 7 -> salvar(service);
                case 8 -> exibir(service.listarOrdenadasPorData());
                case 9 -> editar(service, scanner);
                case 0 -> {
                    salvar(service);
                    System.out.println("Até logo!");
                }
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void cadastrar(AtividadeService service, Scanner scanner) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Matéria: ");
        String materia = scanner.nextLine();

        if (titulo.isBlank() || materia.isBlank()) {
            System.out.println("Título e matéria não podem ficar em branco.");
            return;
        }

        System.out.print("Data de entrega (dd/MM/yyyy): ");

        try {
            LocalDate data = LocalDate.parse(scanner.nextLine(), FORMATO);
            service.cadastrar(new Atividades(titulo, materia, data));
            System.out.println("Atividade cadastrada!");
        } catch (DateTimeParseException e) {
            System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
        } catch (AtividadeDuplicadaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void exibir(List<Atividades> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhuma atividade encontrada.");
            return;
        }
        for (Atividades a : lista) {
            imprimir(a);
        }
    }

    private static void buscar(AtividadeService service, Scanner scanner) {
        System.out.print("Título: ");
        try {
            imprimir(service.buscarPorTitulo(scanner.nextLine()));
        } catch (AtividadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void concluir(AtividadeService service, Scanner scanner) {
        System.out.print("Título: ");
        try {
            service.marcarComoConcluida(scanner.nextLine());
            System.out.println("Atividade marcada como concluída!");
        } catch (AtividadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void remover(AtividadeService service, Scanner scanner) {
        System.out.print("Título: ");
        try {
            service.remover(scanner.nextLine());
            System.out.println("Atividade removida!");
        } catch (AtividadeNaoEncontradaException e) {
            System.out.println(e.getMessage());
        }
    }
    private static void editar(AtividadeService service, Scanner scanner) {
        System.out.print("Título da atividade a editar: ");
        String titulo = scanner.nextLine();
        System.out.print("Nova matéria: ");
        String materia = scanner.nextLine();

        if (materia.isBlank()) {
            System.out.println("A matéria não pode ficar em branco.");
            return;
        }

        System.out.print("Nova data de entrega (dd/MM/yyyy): ");

        try {
            LocalDate data = LocalDate.parse(scanner.nextLine(), FORMATO);
            service.editar(titulo, materia, data);
            System.out.println("Atividade atualizada!");
        } catch (DateTimeParseException e) {
            System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
        } catch (AtividadeNaoEncontradaException | AtividadeDuplicadaException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void imprimir(Atividades a) {
        String situacao = a.isConcluida() ? "Concluída" : "Pendente";
        long dias = a.getDiasRestantes();
        String prazo = dias >= 0 ? "faltam " + dias + " dia(s)" : "atrasada há " + Math.abs(dias) + " dia(s)";
        System.out.println("- " + a.getTitulo() + " | " + a.getMateria()
                + " | entrega: " + a.getDataEntrega().format(FORMATO)
                + " | " + situacao + " | " + prazo);
    }

    private static void salvar(AtividadeService service) {
        try {
            service.salvarEmArquivo(ARQUIVO);
            System.out.println("Dados salvos em " + ARQUIVO);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
}