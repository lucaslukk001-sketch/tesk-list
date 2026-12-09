package teskList.domain.tesk.runner;

public enum Fazer {

    FAZER(1),
    FAZENDO(2),
    FEITO(3);

    private final int valor;

    Fazer(int valor) {
        this.valor = valor;
    }

    public int getfazerenum() {
        return valor;
    }

    public static Fazer feito(int valor) {
        for (Fazer F : Fazer.values()) {
            if (F.getfazerenum() == valor) {
                return F;
            }
        }
        throw new IllegalArgumentException("Código de prioridade inválido: " + valor);
    }
}
