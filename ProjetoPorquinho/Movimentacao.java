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
        // final impede que classes filhas sobrescrevam este metodo.
        if (v <= 0) {
            throw new IllegalArgumentException(
                    "O Porquinho não registra movimentações com valores de R$ 0,00 ou negativos."
            );
        }
        else {
            valor = v;
        }
    }

    public abstract double getImpacto();
    // Retorna o impacto da movimentação no saldo: positivo para depósitos e negativo para gastos.

<<<<<<< HEAD
=======
    public abstract String getDescricao();
    // Retorna descrições.

>>>>>>> v0.3-poo
    public LocalDateTime getData() {
        return data;
    }
}
