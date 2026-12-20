package br.com.joao.bugtracker;

import java.util.List;

public class BugService {
    private final BugRepositorio repositorio;

    public BugService(BugRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Bug cadastrar(String titulo, String descricao, Gravidade gravidade) {
        Bug bug = new Bug(repositorio.proximoId(), titulo, descricao, gravidade);
        repositorio.salvar(bug);
        return bug;
    }

    public List<Bug> listar() {
        return repositorio.listar();
    }

    public List<Bug> filtrarPorGravidade(Gravidade gravidade) {
        return repositorio.listar().stream()
                .filter(b -> b.getGravidade() == gravidade)
                .toList();
    }

    public List<Bug> listarPendentes() {
        return repositorio.listar().stream()
                .filter(b -> b.getStatus() != Status.RESOLVIDO)
                .toList();
    }

    public Bug atualizarStatus(int id, Status status) {
        Bug bug = buscar(id);
        bug.setStatus(status);
        return bug;
    }

    public void remover(int id) {
        if (!repositorio.remover(id)) {
            throw new IllegalArgumentException("Bug não encontrado: " + id);
        }
    }

    public Bug buscar(int id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Bug não encontrado: " + id));
    }
}
