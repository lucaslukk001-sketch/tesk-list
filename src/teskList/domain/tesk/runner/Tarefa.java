package teskList.domain.tesk.runner;


import java.time.LocalDateTime;

public class Tarefa {
    private String Titulo;
    private String tarefa;
    private LocalDateTime data;
    private Prioridade prioriade;
    private int ID;
    private StatusTarefa status = StatusTarefa.setStatusTareafa(1) ;

    public Tarefa(String titulo, int ID, Prioridade prioriade, LocalDateTime data, String tarefa) {
        Titulo = titulo;
        this.ID = ID;
        this.prioriade = prioriade;
        this.data = data;
        this.tarefa = tarefa;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public String getTarefa() {
        return tarefa;
    }

    public void setTarefa(String tarefa) {
        this.tarefa = tarefa;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public Prioridade getPrioriade() {
        return prioriade;
    }

    public void setPrioriade(Prioridade prioriade) {
        this.prioriade = prioriade;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }



}






