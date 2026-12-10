package telas;

import modelo.CategoriaDeposito;
import modelo.Deposito;
import modelo.Porquinho;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AlimentarPorquinho {
    private static final String EMOJI_PORQUINHO = "\uD83D\uDC37";

    public static void alimentarPorquinho(Porquinho porquinho, Scanner scanner) {

        CategoriaDeposito[] todasCategorias = CategoriaDeposito.values();

        System.out.println("=== ALIMENTAR PORQUINHO ===");
        System.out.println();

        BigDecimal valorAlimentado = LeituraDadosUsuario.lerValorPositivo(scanner,
                EMOJI_PORQUINHO + " Hora de alimentar o Porquinho! Quanto você quer guardar? R$",
                "O Porquinho está com fome! Coloque um valor maior que zero.",
                "Ih! O Porquinho não come letras! Digite apenas números.");

        LeituraDadosUsuario.exibirCategoriaDeposito();

        int num = 0;
        while (num < 1 || num > todasCategorias.length) {
            try {
                System.out.print("Digite o número da categoria: ");
                num = scanner.nextInt();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
                System.out.println();

                if (num < 1 || num > todasCategorias.length) {
                    System.out.println("Número inválido. Escolha uma categoria da lista.");
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println("O Porquinho precisa de um número para escolher a categoria.");
                System.out.println();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
            }
        }

        CategoriaDeposito categoria = todasCategorias[num - 1];


        porquinho.alimentarPorquinho(new Deposito(valorAlimentado, categoria));

        System.out.println("SEU PORQUINHO FOI ALIMENTADO!");
        System.out.println("Descrição: " + categoria.getNome());
        System.out.printf("VALOR GUARDADO: %s%n", FormatadorMoeda.formatar(valorAlimentado));
        System.out.println();
    }
}