package telas;

import modelo.Deposito;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;

public class ExibirDeposito {
    public static void exibirDeposito(Porquinho porquinho) {

        int numero = 1;

        for (Deposito deposito : porquinho.getDepositos()) {
            System.out.println(numero + "- DESCRIÇÃO: " + deposito.getDescricao());
            System.out.printf("VALOR: %s%n", FormatadorMoeda.formatar(deposito.getValor()));
            System.out.println("CATEGORIA: " + deposito.getCategoria().getNome());
            System.out.println("DATA: " + FormatadorData.formatar(deposito.getData()));
            System.out.println("---------------------------");
            System.out.println();

            numero++;
        }
    }
}
