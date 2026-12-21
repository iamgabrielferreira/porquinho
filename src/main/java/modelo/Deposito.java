package modelo;

import java.math.BigDecimal;

public class Deposito extends Movimentacao {

    private final CategoriaDeposito categoria;

    public Deposito(BigDecimal valor, CategoriaDeposito categoria) {
        super(valor);
        this.categoria = categoria;
    }

    @Override
    public BigDecimal getImpacto() {
        return getValor();

    }

    @Override
    public String getDescricao() {
        return "Depósito | " + categoria.getNome();
    }

    public CategoriaDeposito getCategoria() {
        return categoria;
    }
}