package teskList.domain.tesk.runner;

public enum StatusTarefa {

    FAZER(1),
    FAZENDO(2),
    FEITO(3);

    private final int valor;

    StatusTarefa(int valor) {
        this.valor = valor;
    }

    public int getStatusTrefa() {
        return valor;
    }

    public static StatusTarefa setStatusTareafa(int valor) {
        for (StatusTarefa F : StatusTarefa.values()) {
            if (F.getStatusTrefa() == valor) {
                return F;
            }
        }
        throw new IllegalArgumentException("Código de prioridade inválido: " + valor);
    }
}
