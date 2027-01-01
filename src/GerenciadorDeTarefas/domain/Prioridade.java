package GerenciadorDeTarefas.domain;

public enum Prioridade {

    BAIXA(1),
    MEDIA(2),
    ALTA(3);

    private int nivelPrioridade;

    Prioridade(int nivelPrioridade) {
        this.nivelPrioridade = nivelPrioridade;
    }

    public int getNivelPrioridade() {
        return nivelPrioridade;
    }

    public Prioridade setPrioridadeEnum(int nivel) {
        for (Prioridade prioridades : Prioridade.values()) {
            if (prioridades.getNivelPrioridade() == nivel) {

                return prioridades;

            }
        }
        throw new IllegalArgumentException("EScolha de prioridade invalida");

    }


}