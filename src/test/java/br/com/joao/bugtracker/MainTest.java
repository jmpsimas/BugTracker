package br.com.joao.bugtracker;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class MainTest {
    private String rodar(String entrada) {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true, StandardCharsets.UTF_8);
        Main.executar(new Scanner(entrada), out, new BugService(new BugRepositorio()));
        return buffer.toString(StandardCharsets.UTF_8);
    }

    @Test
    void opcaoInvalidaNaoEncerraOPrograma() {
        String saida = rodar("9\n0\n");
        assertTrue(saida.contains("Opção inválida."));
        assertTrue(saida.contains("Até logo!"));
    }

    @Test
    void entradaEncerradaNoMeioDoFluxoEhTratada() {
        String saida = rodar("1\nTitulo\n");
        assertTrue(saida.contains("Entrada encerrada."));
        assertTrue(saida.contains("Até logo!"));
    }

    @Test
    void gravidadeEIdInvalidosMostramMensagemClara() {
        String saida = rodar("1\nT\nD\nurgente\n5\nabc\n0\n");
        assertTrue(saida.contains("Gravidade inválida: 'urgente'"));
        assertTrue(saida.contains("ID inválido: 'abc'"));
    }

    @Test
    void menuListaPendentesIgnorandoResolvidos() {
        String saida = rodar("1\nA\nd\nalta\n1\nB\nd\nbaixa\n4\n1\nresolvido\n6\n0\n");
        String[] blocos = saida.split("=== BugTracker ===");
        String opcao6 = blocos[blocos.length - 2];
        assertTrue(opcao6.contains("#2 [BAIXA] [ABERTO] B"));
        assertFalse(opcao6.contains("#1"));
    }
}
