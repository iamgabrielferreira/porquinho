package modelo;

import java.math.BigDecimal;

public class GastoPorquinho extends Movimentacao {
    private final String descricao;
    private final Categoria categoria;

    public GastoPorquinho(String descricao, BigDecimal valor, Categoria categoria) {
        super(valor);
        this.descricao = validarDescricao(descricao);
        this.categoria = validarCategoria(categoria);
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    private String validarDescricao(String d) {
        if (d != null) {
            d = d.strip();
        }

        if (d == null || d.isEmpty()) {
            throw new IllegalArgumentException(
                "Seu Porquinho precisa saber onde o dinheiro foi gasto."
            );
        }

        return d;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    private Categoria validarCategoria(Categoria c) {
        if (c == null) {
            throw new IllegalArgumentException(
                    "O Porquinho aceita apenas gastos que possuem categoria."
            );
        }

        return c;
    }

    @Override
    public BigDecimal getImpacto() {
        return getValor().negate();
    }
}
