import java.util.ArrayList;
import java.util.Comparator;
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

    public List<GastoPorquinho> getGastos() {
        ArrayList<GastoPorquinho> gastos = new ArrayList<>();
        // cria uma cópia da lista original

        for (Movimentacao gasto : movimentacoes) {
            if (gasto instanceof GastoPorquinho) {
                gastos.add((GastoPorquinho) gasto);
            }
        }
        return List.copyOf(gastos);
    }

    public List<Deposito> getDepositos() {
        ArrayList<Deposito> depositos = new ArrayList<>();
        // cria uma cópia da lista original

        for (Movimentacao deposito : movimentacoes) {
            if (deposito instanceof Deposito) {
                depositos.add((Deposito) deposito);
            }
        }
        return List.copyOf(depositos);
    }

    public void cadastrarGasto(String desc, double valor, Categoria cat) {
        GastoPorquinho gasto = new GastoPorquinho(desc, valor, cat);
        movimentacoes.add(gasto);
    }

    public GastoPorquinho excluirGasto(int indice) {

        if (indice < 0 || indice >= movimentacoes.size()) {
            throw new IllegalArgumentException(
                    "Posição inválida. Digite uma posição existente."
            );
        }

        Movimentacao movimentacao = movimentacoes.get(indice);
        // pega uma movimentação específica da lista usando o índice informado.

        if (!(movimentacao instanceof GastoPorquinho)) {
            throw new IllegalArgumentException(
                    "A movimentação selecionada não é um gasto."
            );
        }
        return (GastoPorquinho) movimentacoes.remove(indice);
    }

    public List<Movimentacao> getMovimentacoes() {
        List<Movimentacao> copia = new ArrayList<>(movimentacoes);

        copia.sort(
                Comparator.comparing(Movimentacao::getData).reversed()
        );

        return List.copyOf(movimentacoes);
        // Retorna uma cópia imutável da lista, impedindo alterações diretas na coleção original. Seria uma cópia da lista original.
    }
}

// sort(): ordena a lista.
// Comparator.comparing(): define o critério de ordenação.
// reversed(): inverte a ordem, exibindo as movimentações mais recentes primeiro.

