package telas;

import modelo.Deposito;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;

import java.math.BigDecimal;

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

            System.out.printf("%d- %s |  %s | DATA: %s%n",
                    numero,
                    deposito.getCategoria().getNome(),
                    FormatadorMoeda.formatar(deposito.getValor()),
                    FormatadorData.formatar(deposito.getData()));

            System.out.println();
            System.out.println("-----------------------------------------");
            System.out.println();

            numero++;
        }

        BigDecimal cofreFechado = porquinho.getTotalGuardado();

        System.out.printf("TOTAL DEPOSITADO: %s%n", FormatadorMoeda.formatar(cofreFechado));
        System.out.println();
    }
}
