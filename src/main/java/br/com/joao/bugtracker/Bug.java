package br.com.joao.bugtracker;

public class Bug {
    private final int id;
    private final String titulo;
    private final String descricao;
    private final Gravidade gravidade;
    private Status status;

    public Bug(int id, String titulo, String descricao, Gravidade gravidade) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título é obrigatório.");
        }
        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("A descrição é obrigatória.");
        }
        if (gravidade == null) {
            throw new IllegalArgumentException("A gravidade é obrigatória.");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.descricao = descricao.trim();
        this.gravidade = gravidade;
        this.status = Status.ABERTO;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public Gravidade getGravidade() { return gravidade; }
    public Status getStatus() { return status; }

    public void setStatus(Status status) {
        if (status == null) {
            throw new IllegalArgumentException("O status é obrigatório.");
        }
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("#%d [%s] [%s] %s - %s", id, gravidade, status, titulo, descricao);
    }
}
