public class Deposito extends Movimentacao {

    public Deposito(double valor) {
        super(valor);
        // chama construtor da classe mãe
    }

    @Override
    public double getImpacto() {
        return getValor();
        // Retorna o valor positivo para getImpacto, pois depósitos aumentam o saldo.

    }

    @Override
    public String getDescricao() {
        return "Déposito";
    }
}

