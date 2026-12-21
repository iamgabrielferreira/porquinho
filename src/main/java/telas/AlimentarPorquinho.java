package telas;

import modelo.CategoriaDeposito;
import modelo.Deposito;
import modelo.Porquinho;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.math.BigDecimal;
import java.util.Scanner;

public class AlimentarPorquinho {

    private static final String EMOJI_PORQUINHO = "\uD83D\uDC37";

    public static void alimentarPorquinho(Porquinho porquinho, Scanner scanner) {

        CategoriaDeposito[] todasCategorias = CategoriaDeposito.values();

        System.out.println("=== ALIMENTAR PORQUINHO ===");
        System.out.println();

        BigDecimal valorAlimentado = LeituraDadosUsuario.lerValorPositivo(
                scanner,
                EMOJI_PORQUINHO + " Hora de alimentar o Porquinho! Quanto você quer guardar? R$",
                "O Porquinho está com fome! Coloque um valor maior que zero.",
                "Informe um valor.",
                "Ih! O Porquinho não come letras! Digite apenas números.",
                "Digite um valor com no máximo duas casas decimais.",
                "Não há mais dados de entrada disponíveis."
        );

        System.out.println("== CATEGORIAS DE DEPÓSITOS ==");

        for (int i = 0; i < todasCategorias.length; i++) {
            System.out.println((i + 1) + "- " + todasCategorias[i].getNome());
        }

        int num = LeituraDadosUsuario.lerOpcaoNumerica(
                scanner,
                1,
                todasCategorias.length,
                "Digite o número da categoria: ",
                "Número inválido. Escolha uma categoria da lista.",
                "O Porquinho precisa de um número para escolher a categoria.",
                "Não há mais dados de entrada disponíveis."
        );

        CategoriaDeposito categoria = todasCategorias[num - 1];

        porquinho.alimentarPorquinho(new Deposito(valorAlimentado, categoria));

        System.out.println("SEU PORQUINHO FOI ALIMENTADO!");
        System.out.println("Descrição: " + categoria.getNome());
        System.out.printf("VALOR GUARDADO: %s%n", FormatadorMoeda.formatar(valorAlimentado));
        System.out.println();
    }
}
