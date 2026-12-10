package utilitarios;

import modelo.Categoria;
import modelo.CategoriaDeposito;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class LeituraDadosUsuario {
    public static BigDecimal lerValorPositivo(Scanner scanner,
                                              String textoPergunta,
                                              String avisoValorMenorOuIgualZero,
                                              String avisoEntradaInvalida) {
        while (true) {
            System.out.print(textoPergunta);
            String entrada = lerLinhaOuEncerrar(scanner).trim().replace(",", ".");
            System.out.println();

            if (entrada.isEmpty()) {
                System.out.println(avisoEntradaInvalida);
                System.out.println();
                continue;
            }

            BigDecimal valor;
            try {
                valor = new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("O porquinho não aceita entrada de letras.");
                System.out.println();
                continue;
            }

            if (valor.stripTrailingZeros().scale() > 2) {
                System.out.println("Digite um valor com no máximo duas casas decimais.");
                System.out.println();
                continue;
            }

            if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                System.out.println(avisoValorMenorOuIgualZero);
                System.out.println();
                continue;
            }

            return valor;
        }
    }

    public static String lerLinhaOuEncerrar(Scanner scanner) {
        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException(
                    "Entrada inválida."
            );
        }
        return scanner.nextLine();
    }

    public static void  exibirCategoriaGasto() {
        Categoria[] categorias = Categoria.values();

        System.out.println("== CATEGORIAS DE GASTOS ==");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + "- " + categorias[i].getNome());
        }
    }

    public static void exibirCategoriaDeposito() {
        CategoriaDeposito[] categorias = CategoriaDeposito.values();

        System.out.println("== CATEGORIAS DE DEPÓSITOS ==");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println((i + 1) + "- " + categorias[i].getNome());
        }
    }
}