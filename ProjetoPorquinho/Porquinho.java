public class Deposito extends Movimentacao {

    private final CategoriaDeposito categoria;

    public Deposito(double valor, CategoriaDeposito categoria) {
        super(valor);
        this.categoria = categoria;
        // chama construtor da classe mãe
    }

    @Override
    public double getImpacto() {
        return getValor();
        // Retorna o valor positivo para getImpacto, pois depósitos aumentam o saldo.

    }

    @Override
    public String getDescricao() {
        return "Depósito | " + categoria.getNome();
    }

    public CategoriaDeposito getCategoria() {
        return categoria;
    }
}
