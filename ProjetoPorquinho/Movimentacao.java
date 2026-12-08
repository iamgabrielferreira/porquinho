import java.time.LocalDateTime;

public abstract class Movimentacao {
    private double valor;
    private final LocalDateTime data;

    public Movimentacao(double valor) {
        setValor(valor);
        this.data = LocalDateTime.now();
    }

    public double getValor() {
        return valor;
    }

    private final void setValor(double v) {
        if (Double.isNaN(v) || Double.isInfinite(v)) {
            throw new IllegalArgumentException(
                    "O Porquinho não aceita valores inválidos. Informe um valor positivo e finito."
            );
        }
        if (v <= 0) {
            throw new IllegalArgumentException(
                    "O Porquinho não registra movimentações com valores de R$ 0,00 ou negativos."
            );
        } else {
            valor = v;
        }
    }

    public abstract double getImpacto();

    public abstract String getDescricao();

    public LocalDateTime getData() {
        return data;
    }
}
