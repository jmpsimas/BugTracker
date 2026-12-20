package br.com.joao.bugtracker;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BugServiceTest {
    private BugService service;

    @BeforeEach
    void setUp() {
        service = new BugService(new BugRepositorio());
    }

    @Test
    void cadastraBugsComIdsSequenciaisEStatusAberto() {
        Bug a = service.cadastrar("Login falha", "Erro 500 ao entrar", Gravidade.ALTA);
        Bug b = service.cadastrar("Typo", "Ortografia errada", Gravidade.BAIXA);
        assertEquals(1, a.getId());
        assertEquals(2, b.getId());
        assertEquals(Status.ABERTO, a.getStatus());
    }

    @Test
    void rejeitaTituloVazioOuNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(" ", "desc", Gravidade.MEDIA));
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar(null, "desc", Gravidade.MEDIA));
    }

    @Test
    void filtraPorGravidade() {
        service.cadastrar("A", "a", Gravidade.ALTA);
        service.cadastrar("B", "b", Gravidade.BAIXA);
        service.cadastrar("C", "c", Gravidade.ALTA);
        List<Bug> altas = service.filtrarPorGravidade(Gravidade.ALTA);
        assertEquals(2, altas.size());
        assertTrue(altas.stream().allMatch(x -> x.getGravidade() == Gravidade.ALTA));
    }

    @Test
    void atualizaStatusDoBug() {
        Bug bug = service.cadastrar("A", "a", Gravidade.MEDIA);
        service.atualizarStatus(bug.getId(), Status.RESOLVIDO);
        assertEquals(Status.RESOLVIDO, service.buscar(bug.getId()).getStatus());
    }

    @Test
    void removeBugEFalhaParaIdInexistente() {
        Bug bug = service.cadastrar("A", "a", Gravidade.MEDIA);
        service.remover(bug.getId());
        assertTrue(service.listar().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> service.remover(99));
    }
}
