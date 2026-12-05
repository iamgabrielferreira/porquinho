import java.util.List;

public class Extrato {
    public static void exibir(Porquinho porquinho) {
        List<Movimentacao> movimentacoes = porquinho.getMovimentacoes();

        int numero = 1;

        System.out.println("=== EXTRATO ===");
        System.out.println("= PORQUINHO =");
        System.out.println();

        if (movimentacoes.isEmpty()) {
            System.out.println("Não há movimentações cadastradas.");
            System.out.println();

            return;
        }

        for (Movimentacao movimentacao : movimentacoes) {
            System.out.printf("%n%02d - %s%n", numero, movimentacao.getDescricao());

            System.out.printf("     Valor: %s R$ %.2f%n",
                    movimentacao.getImpacto() >= 0 ? "+" : "-", // uso do operador ternário
                    Math.abs(movimentacao.getImpacto()));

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
