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

    public void setValor(double v) {
        if (v <= 0) {
            throw new IllegalArgumentException(
                    "O Porquinho não registra movimentações com valores de R$ 0,00 ou negativos."
            );
        }
        else {
            valor = v;
        }
    }

    public LocalDateTime getData() {
        return data;
    }
}

