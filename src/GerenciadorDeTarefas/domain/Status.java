package GerenciadorDeTarefas.domain;

public enum Status {

    FAZER(1),
    FAZENDO(2),
    FEITO(3);

    private int nivelStatus;

    Status(int nivelStatus){
        this.nivelStatus = nivelStatus;

    }

    private int getNivelStatus(){
        return nivelStatus;
    }

    public Status setStatusEnum(int nivelStatus){
        for(Status status : Status.values()){
            if(status.getNivelStatus() == nivelStatus){

                return status;

            }
        }

        throw new IllegalArgumentException();
    }




}
