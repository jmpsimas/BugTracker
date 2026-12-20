package br.com.joao.bugtracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BugRepositorio {
    private final List<Bug> bugs = new ArrayList<>();
    private int proximoId = 1;

    public int proximoId() {
        return proximoId;
    }

    public void salvar(Bug bug) {
        bugs.add(bug);
        proximoId = Math.max(proximoId, bug.getId() + 1);
    }

    public List<Bug> listar() {
        return List.copyOf(bugs);
    }

    public Optional<Bug> buscarPorId(int id) {
        return bugs.stream().filter(b -> b.getId() == id).findFirst();
    }

    public boolean remover(int id) {
        return bugs.removeIf(b -> b.getId() == id);
    }
}
