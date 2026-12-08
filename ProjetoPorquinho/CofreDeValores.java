import java.math.BigDecimal;
import java.math.RoundingMode;

public class CofreDeValores {
    public static void cofrinho(Porquinho porquinho) {

        int numero = 1;

        System.out.println("== COFRE DE VALORES ==");
        System.out.println("=== DEPOSITADOS ===");
        System.out.println();

        if (porquinho.getDepositos().isEmpty()) {
            System.out.println("Seu porquinho está vazio. \nDeposite valores para acessar seu Cofre de Valores.");
            System.out.println();
            return;
        }

        for (Deposito deposito : porquinho.getDepositos()) {

            System.out.printf("%d- %s | R$ %s | DATA: %s%n",
                    numero,
                    deposito.getCategoria().getNome(),
                    deposito.getValor()
                            .setScale(2, RoundingMode.HALF_UP)
                            .toPlainString(),
                    FormatadorData.formatar(deposito.getData()));

            System.out.println();
            System.out.println("-----------------------------------------");
            System.out.println();

            numero++;
        }

        BigDecimal cofreFechado = porquinho.getTotalGuardado();

        System.out.printf("TOTAL DEPOSITADO: R$%s%n", cofreFechado.setScale(2, RoundingMode.HALF_UP).toPlainString());
        System.out.println();
    }
}
