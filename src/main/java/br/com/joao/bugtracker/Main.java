package br.com.joao.bugtracker;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        executar(new Scanner(System.in, StandardCharsets.UTF_8), out, new BugService(new BugRepositorio()));
    }

    static void executar(Scanner in, PrintStream out, BugService service) {
        try {
            boolean rodando = true;
            while (rodando) {
                menu(out);
                try {
                    switch (ler(in, out, "Opção: ").trim()) {
                        case "1" -> {
                            String titulo = ler(in, out, "Título: ");
                            String descricao = ler(in, out, "Descrição: ");
                            Gravidade g = lerEnum(in, out, Gravidade.class);
                            out.println("Cadastrado: " + service.cadastrar(titulo, descricao, g));
                        }
                        case "2" -> imprimir(out, service.listar());
                        case "3" -> imprimir(out, service.filtrarPorGravidade(lerEnum(in, out, Gravidade.class)));
                        case "4" -> {
                            int id = lerId(in, out);
                            out.println("Atualizado: " + service.atualizarStatus(id, lerEnum(in, out, Status.class)));
                        }
                        case "5" -> {
                            service.remover(lerId(in, out));
                            out.println("Removido.");
                        }
                        case "6" -> imprimir(out, service.listarPendentes());
                        case "0" -> rodando = false;
                        default -> out.println("Opção inválida.");
                    }
                } catch (IllegalArgumentException e) {
                    out.println("Erro: " + e.getMessage());
                }
            }
        } catch (NoSuchElementException | IllegalStateException e) {
            out.println();
            out.println("Entrada encerrada.");
        }
        out.println("Até logo!");
    }

    private static void menu(PrintStream out) {
        out.println("""

                === BugTracker ===
                1 - Cadastrar bug
                2 - Listar bugs
                3 - Filtrar por gravidade
                4 - Atualizar status
                5 - Remover bug
                6 - Listar pendentes
                0 - Sair""");
    }

    private static String ler(Scanner in, PrintStream out, String rotulo) {
        out.print(rotulo);
        return in.nextLine();
    }

    private static int lerId(Scanner in, PrintStream out) {
        String entrada = ler(in, out, "ID: ").trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("ID inválido: '" + entrada + "'. Digite um número inteiro.");
        }
    }

    private static <E extends Enum<E>> E lerEnum(Scanner in, PrintStream out, Class<E> tipo) {
        String valores = String.join("/", Arrays.stream(tipo.getEnumConstants()).map(Enum::name).toList());
        String entrada = ler(in, out, tipo.getSimpleName() + " (" + valores + "): ").trim();
        try {
            return Enum.valueOf(tipo, entrada.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    tipo.getSimpleName() + (tipo == Gravidade.class ? " inválida" : " inválido") + ": '" + entrada + "'. Use: " + valores);
        }
    }

    private static void imprimir(PrintStream out, List<Bug> bugs) {
        if (bugs.isEmpty()) {
            out.println("Nenhum bug encontrado.");
        } else {
            bugs.forEach(out::println);
        }
    }
}
