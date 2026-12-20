package br.com.joao.bugtracker;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BugService service = new BugService(new BugRepositorio());
        Scanner in = new Scanner(System.in);
        boolean rodando = true;
        while (rodando) {
            System.out.println("""

                === BugTracker ===
                1 - Cadastrar bug
                2 - Listar bugs
                3 - Filtrar por gravidade
                4 - Atualizar status
                5 - Remover bug
                0 - Sair""");
            System.out.print("Opção: ");
            if (!in.hasNextLine()) {
                break;
            }
            try {
                switch (in.nextLine().trim()) {
                    case "1" -> {
                        String titulo = ler(in, "Título: ");
                        String descricao = ler(in, "Descrição: ");
                        Gravidade g = lerEnum(in, Gravidade.class);
                        System.out.println("Cadastrado: " + service.cadastrar(titulo, descricao, g));
                    }
                    case "2" -> imprimir(service.listar());
                    case "3" -> imprimir(service.filtrarPorGravidade(lerEnum(in, Gravidade.class)));
                    case "4" -> {
                        int id = Integer.parseInt(ler(in, "ID: "));
                        System.out.println("Atualizado: " + service.atualizarStatus(id, lerEnum(in, Status.class)));
                    }
                    case "5" -> {
                        service.remover(Integer.parseInt(ler(in, "ID: ")));
                        System.out.println("Removido.");
                    }
                    case "0" -> rodando = false;
                    default -> System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        System.out.println("Até logo!");
    }

    private static String ler(Scanner in, String rotulo) {
        System.out.print(rotulo);
        return in.nextLine();
    }

    private static <E extends Enum<E>> E lerEnum(Scanner in, Class<E> tipo) {
        String valores = String.join("/", java.util.Arrays.stream(tipo.getEnumConstants()).map(Enum::name).toList());
        String entrada = ler(in, tipo.getSimpleName() + " (" + valores + "): ");
        return Enum.valueOf(tipo, entrada.trim().toUpperCase());
    }

    private static void imprimir(List<Bug> bugs) {
        if (bugs.isEmpty()) {
            System.out.println("Nenhum bug encontrado.");
        } else {
            bugs.forEach(System.out::println);
        }
    }
}
