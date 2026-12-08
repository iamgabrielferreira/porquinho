import java.math.BigDecimal;

public class GastoPorquinho extends Movimentacao {
    private String descricao;
    private Categoria categoria;

    public GastoPorquinho(String descricao, BigDecimal valor, Categoria categoria) {
        super(valor);
        setDescricao(descricao);
        setCategoria(categoria);
    }

    @Override
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String d) {
        if (d != null) {
            d = d.strip();
        }

        if (d == null || d.isEmpty()) {
            throw new IllegalArgumentException(
                "Seu Porquinho precisa saber onde o dinheiro foi gasto."
            );
        }
        else {
            descricao = d;
        }
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria cat) {
        if (cat == null) {
            throw new IllegalArgumentException(
                    "O Porquinho aceita apenas gastos que possuem categoria."
            );
        }
        else {
            categoria = cat;
        }
    }

    @Override
    public BigDecimal getImpacto() {
        return getValor().negate();
    }
}
