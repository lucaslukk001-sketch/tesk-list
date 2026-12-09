package teskList.domain.tesk.runner;


import java.time.LocalDateTime;

public class Tesk {
    private String Titulo;
    private String tarefa;
    private LocalDateTime data;
    private priority prioriade;
    private int ID;
    private Fazer FeitoOuNao = Fazer.feito(1) ;

    public Tesk(String titulo, int ID, priority prioriade, LocalDateTime data, String tarefa) {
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

    public priority getPrioriade() {
        return prioriade;
    }

    public void setPrioriade(priority prioriade) {
        this.prioriade = prioriade;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public Fazer getFeitoOuNao() {
        return FeitoOuNao;
    }

    public void setFeitoOuNao(Fazer feitoOuNao) {
        FeitoOuNao = feitoOuNao;
    }



}






