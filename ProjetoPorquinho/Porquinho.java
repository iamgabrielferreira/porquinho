import java.util.ArrayList;
import java.util.List;

public class Porquinho {
    private ArrayList<Movimentacao> movimentacoes = new ArrayList<>();

    public Porquinho () {
    }

    public double getTotalGasto() {
        double soma = 0;
        for (Movimentacao gasto : movimentacoes) {
            if (gasto instanceof GastoPorquinho) {
                // instanceof: verifica se o objeto pertence a determinada classe.
                soma += gasto.getValor();
            }
        }
        return soma;
    }

    public double getTotalGuardado() {
        double soma = 0;
        for (Movimentacao deposito : movimentacoes) {
            if (deposito instanceof Deposito) {
                // instanceof: verifica se o objeto pertence a determinada classe.
                soma += deposito.getValor();
            }
        }
        return soma;
    }

    public double getSaldo() {
        double saldo = 0;

        for (Movimentacao movimentacao : movimentacoes) {
            saldo += movimentacao.getImpacto();
        }
        return saldo;
    }

    public void alimentarPorquinho(Deposito deposito) {
        if (deposito == null) {
            throw new IllegalArgumentException(
                    "O Porquinho precisa de um depósito válido."
            );

        } else {
            this.movimentacoes.add(deposito);
        }
    }

    public void cadastrarGasto(String desc, double valor, Categoria cat) {
        GastoPorquinho gasto = new GastoPorquinho(desc, valor, cat);
        movimentacoes.add(gasto);
    }

    public Movimentacao excluirGasto(int indice) {

        if (indice < 0 || indice >= movimentacoes.size()) {
            throw new IllegalArgumentException(
                    "Posição inválida. Digite a posição do gasto que deseja excluir."
            );
        }
        else {
            return movimentacoes.remove(indice);
        }
    }

    public List<Movimentacao> getGastos() {
        return List.copyOf(movimentacoes);
        // Retorna uma cópia imutável da lista, impedindo alterações diretas na coleção original. Seria uma cópia da lista original.
    }

    public List<Movimentacao> getDepositos() {
        return List.copyOf(movimentacoes);
    }
}

