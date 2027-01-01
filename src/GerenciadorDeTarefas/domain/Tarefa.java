package GerenciadorDeTarefas.domain;

import java.time.LocalDateTime;

public class Tarefa {
    private String titulo;
    private String tarefa;
    private int ID;
    private Prioridade prioridade;
    private Status status = Status.FAZER;
    private LocalDateTime data;
    private final LocalDateTime dataCriacao;


    public Tarefa(LocalDateTime data, LocalDateTime dataCriacao, Status status, Prioridade prioridade, int ID, String tarefa, String titulo) {
        this.data = data;
        this.dataCriacao = dataCriacao;
        this.status = status;
        this.prioridade = prioridade;
        this.ID = ID;
        this.tarefa = tarefa;
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public String getTarefa() {
        return tarefa;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }
}
