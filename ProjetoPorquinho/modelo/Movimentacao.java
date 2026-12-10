package modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Movimentacao {
    private BigDecimal valor;
    private final LocalDateTime data;

    public Movimentacao(BigDecimal valor) {
        setValor(valor);
        this.data = LocalDateTime.now();
    }

    public BigDecimal getValor() {
        return valor;
    }

    private final void setValor(BigDecimal v) {
        if (v == null || v.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "O Porquinho não registra movimentações com valores de R$ 0,00 ou negativos."
            );
        } else {
            valor = v;
        }
    }

    public abstract BigDecimal getImpacto();

    public abstract String getDescricao();

    public LocalDateTime getData() {
        return data;
    }
}

