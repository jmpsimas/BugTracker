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

    @Test
    void listaApenasBugsPendentes() {
        Bug a = service.cadastrar("A", "a", Gravidade.ALTA);
        Bug b = service.cadastrar("B", "b", Gravidade.BAIXA);
        Bug c = service.cadastrar("C", "c", Gravidade.MEDIA);
        service.atualizarStatus(a.getId(), Status.RESOLVIDO);
        service.atualizarStatus(b.getId(), Status.EM_ANDAMENTO);
        List<Bug> pendentes = service.listarPendentes();
        assertEquals(List.of(b, c), pendentes);
    }

    @Test
    void cadastroInvalidoNaoConsomeId() {
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar("", "d", Gravidade.ALTA));
        assertThrows(IllegalArgumentException.class, () -> service.cadastrar("t", "d", null));
        assertEquals(1, service.cadastrar("ok", "ok", Gravidade.ALTA).getId());
    }

    @Test
    void falhaAoBuscarOuAtualizarIdInexistente() {
        assertThrows(IllegalArgumentException.class, () -> service.buscar(42));
        assertThrows(IllegalArgumentException.class, () -> service.atualizarStatus(42, Status.RESOLVIDO));
    }

    @Test
    void listaRetornadaNaoPermiteModificacao() {
        service.cadastrar("A", "a", Gravidade.ALTA);
        assertThrows(UnsupportedOperationException.class, () -> service.listar().clear());
    }

    @Test
    void idNaoERecicladoAposRemocao() {
        Bug a = service.cadastrar("A", "a", Gravidade.ALTA);
        service.remover(a.getId());
        assertEquals(2, service.cadastrar("B", "b", Gravidade.ALTA).getId());
    }
}
