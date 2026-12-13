package teskList.domain.tesk.runner;

public enum Prioridade {

    BAIXA(1),
    MEDIA(2),
    ALTA(3);

    private final int valor;

    Prioridade(int valor) {
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public static Prioridade deValor(int valor) {
        for (Prioridade p : Prioridade.values()) {
            if (p.getValor() == valor) {
                return p;
            }
        }
        throw new IllegalArgumentException("Código de prioridade inválido: " + valor);
    }

}
