package modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Porquinho {
    private final List<Movimentacao> movimentacoes = new ArrayList<>();

    public Porquinho () {
    }

    public BigDecimal getTotalGasto() {
        BigDecimal soma = BigDecimal.ZERO;
        for (Movimentacao gasto : movimentacoes) {
            if (gasto instanceof GastoPorquinho) {
                soma = soma.add(gasto.getValor());
            }
        }
        return soma;
    }

    public BigDecimal getTotalGuardado() {
        BigDecimal soma = BigDecimal.ZERO;
        for (Movimentacao deposito : movimentacoes) {
            if (deposito instanceof Deposito) {
                soma = soma.add(deposito.getValor());
            }
        }
        return soma;
    }

    public BigDecimal getSaldo() {
        BigDecimal saldo = BigDecimal.ZERO;

        for (Movimentacao movimentacao : movimentacoes) {
            saldo = saldo.add(movimentacao.getImpacto());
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

        for (Movimentacao gasto : movimentacoes) {
            if (gasto instanceof GastoPorquinho) {
                gastos.add((GastoPorquinho) gasto);
            }
        }
        return List.copyOf(gastos);
    }

    public List<Deposito> getDepositos() {
        ArrayList<Deposito> depositos = new ArrayList<>();

        for (Movimentacao deposito : movimentacoes) {
            if (deposito instanceof Deposito) {
                depositos.add((Deposito) deposito);
            }
        }
        return List.copyOf(depositos);
    }

    public void cadastrarGasto(String desc, BigDecimal valor, Categoria cat) {
        GastoPorquinho gasto = new GastoPorquinho(desc, valor, cat);
        movimentacoes.add(gasto);
    }

    public GastoPorquinho excluirGasto(int indice) {

        List<GastoPorquinho> gastos = getGastos();

        if (indice < 0 || indice >= gastos.size()) {
            throw new IllegalArgumentException(
                    "Posição inválida. Digite uma posição existente."
            );
        }

        GastoPorquinho gasto = gastos.get(indice);

        movimentacoes.remove(gasto);

        return gasto;
    }

    public Deposito excluirDeposito(int indice) {

        List<Deposito> depositos = getDepositos();

        if (indice < 0 || indice >= depositos.size()) {
            throw new IllegalArgumentException(
                    "Posição inválida. Digite uma posição existente."
            );
        }

        Deposito deposito = depositos.get(indice);

        movimentacoes.remove(deposito);

        return deposito;
    }

    public List<Movimentacao> getMovimentacoes() {
        List<Movimentacao> copia = new ArrayList<>(movimentacoes);

        copia.sort(
                Comparator.comparing(Movimentacao::getData).reversed()
        );

        return List.copyOf(copia);
    }
}