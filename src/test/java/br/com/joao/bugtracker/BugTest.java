package br.com.joao.bugtracker;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BugTest {
    @Test
    void rejeitaDescricaoNulaOuVazia() {
        assertThrows(IllegalArgumentException.class, () -> new Bug(1, "t", null, Gravidade.ALTA));
        assertThrows(IllegalArgumentException.class, () -> new Bug(1, "t", "  ", Gravidade.ALTA));
    }

    @Test
    void rejeitaGravidadeNula() {
        assertThrows(IllegalArgumentException.class, () -> new Bug(1, "t", "d", null));
    }

    @Test
    void rejeitaStatusNulo() {
        Bug bug = new Bug(1, "t", "d", Gravidade.BAIXA);
        assertThrows(IllegalArgumentException.class, () -> bug.setStatus(null));
    }

    @Test
    void removeEspacosExtrasDeTituloEDescricao() {
        Bug bug = new Bug(1, "  titulo  ", "  desc ", Gravidade.MEDIA);
        assertEquals("titulo", bug.getTitulo());
        assertEquals("desc", bug.getDescricao());
    }
}
