import java.math.BigDecimal;
import java.math.RoundingMode;

public class ResumoFinanceiro {
    public static void resumoFinanceiro(Porquinho porquinho) {

        System.out.println("=== CALCULAR TOTAL GASTO ===");
        System.out.println();

        if (porquinho.getGastos().isEmpty()) {
            System.out.println("Nenhum gasto cadastrado. \nParabéns! O Porquinho está feliz e seu dinheiro está seguro.");
            System.out.println();
            return;
        }

        BigDecimal somaGastos = porquinho.getTotalGasto();
        BigDecimal valorGuardado = porquinho.getTotalGuardado();
        BigDecimal sobraValor =  porquinho.getSaldo();

        if (sobraValor.compareTo(BigDecimal.ZERO) < 0) {

            System.out.println("ATENÇÃO! O seu Porquinho está no vermelho! \nO valor dos gastos ultrapassou o saldo disponível.");
            System.out.printf("É necessário repor R$%s para ficar em dia.%n", sobraValor.abs().setScale(2, RoundingMode.HALF_UP).toPlainString());
            System.out.println();
        }

        System.out.printf("TOTAL GUARDADO: R$%s%n", valorGuardado.setScale(2, RoundingMode.HALF_UP).toPlainString());
        System.out.printf("GASTO TOTAL: R$%s%n", somaGastos.setScale(2, RoundingMode.HALF_UP).toPlainString());
        System.out.printf("VALOR RESTANTE: R$ %s%n", sobraValor.setScale(2, RoundingMode.HALF_UP).toPlainString());
        System.out.println();
    }
}