import java.math.BigDecimal;
import java.math.RoundingMode;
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

        System.out.println("== CATEGORIAS DE DEPÓSITOS ==");
        for (int i = 0; i < todasCategorias.length; i++) {
            System.out.println((i + 1) + "- " + todasCategorias[i].getNome());
        }

        int num = 0;
        while (num < 1 || num > todasCategorias.length) {
            try {
                System.out.print("Digite o número da categoria: ");
                num = scanner.nextInt();
                scanner.nextLine();
                System.out.println();

                if (num < 1 || num > todasCategorias.length) {
                    System.out.println("Número inválido. Escolha uma categoria da lista.");
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println("O Porquinho precisa de um número para escolher a categoria.");
                System.out.println();
                scanner.nextLine();
            }
        }

        CategoriaDeposito categoria = todasCategorias[num - 1];


        porquinho.alimentarPorquinho(new Deposito(valorAlimentado, categoria));
        // Solicita ao objeto Porquinho que armazene o valor alimentado em sua lista interna.


        System.out.println("SEU PORQUINHO FOI ALIMENTADO!");
        System.out.println("Descrição: " + categoria.getNome());
        System.out.printf("VALOR GUARDADO: R$%s%n", valorAlimentado.setScale(2, RoundingMode.HALF_UP).toPlainString());
        System.out.println();
    }
}