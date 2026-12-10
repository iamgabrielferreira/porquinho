package telas;

import modelo.Movimentacao;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;

import java.math.BigDecimal;
import java.util.List;

public class Extrato {
    public static void exibir(Porquinho porquinho) {
        List<Movimentacao> movimentacoes = porquinho.getMovimentacoes();

        System.out.println("========================================");
        System.out.println("               PORQUINHO");
        System.out.println("          EXTRATO FINANCEIRO");
        System.out.println("========================================");

        int numero = 1;

        if (movimentacoes.isEmpty()) {
            System.out.println();
            System.out.println("   Nenhuma movimentação encontrada.");
            System.out.println("========================================");
            System.out.println();
            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {
            System.out.printf("%n%02d - %s%n", numero, movimentacao.getDescricao());

            System.out.printf("     Valor: %s %s%n",
                    movimentacao.getImpacto().compareTo(BigDecimal.ZERO) >= 0 ? "+" : "-",
                    FormatadorMoeda.formatar(movimentacao.getImpacto().abs()));

            System.out.println("     Data: " +
                    FormatadorData.formatar(movimentacao.getData()));

            System.out.println("----------------------------------------");

            numero++;
        }

        System.out.println();
        System.out.println("       FIM DO EXTRATO");
        System.out.println("========================================");
        System.out.println();
    }
}
