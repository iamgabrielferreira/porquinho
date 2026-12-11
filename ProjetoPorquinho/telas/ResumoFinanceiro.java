package telas;

import modelo.Porquinho;
import utilitarios.FormatadorMoeda;

import java.math.BigDecimal;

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
            System.out.printf("É necessário repor %s para ficar em dia.%n", FormatadorMoeda.formatar(sobraValor));
            System.out.println();
        }

        System.out.printf("TOTAL GUARDADO: %s%n", FormatadorMoeda.formatar(valorGuardado));
        System.out.printf("GASTO TOTAL: %s%n", FormatadorMoeda.formatar(somaGastos));
        System.out.printf("VALOR RESTANTE:  %s%n", FormatadorMoeda.formatar(sobraValor.abs()));
        System.out.println();
    }
}