package utilitarios;

import java.math.BigDecimal;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class LeituraDadosUsuario {

    public static BigDecimal lerValorPositivo(
            Scanner scanner,
            String textoPergunta,
            String avisoValorMenorOuIgualZero,
            String avisoEntradaVazia,
            String avisoEntradaNaoNumerica,
            String avisoPrecisaoInvalida,
            String mensagemEOF) {

        while (true) {
            System.out.print(textoPergunta);

            String entrada = lerLinhaOuEncerrar(scanner, mensagemEOF)
                    .trim()
                    .replace(",", ".");

            System.out.println();

            if (entrada.isEmpty()) {
                System.out.println(avisoEntradaVazia);
                System.out.println();
                continue;
            }

            BigDecimal valor;

            try {
                valor = new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println(avisoEntradaNaoNumerica);
                System.out.println();
                continue;
            }

            if (valor.stripTrailingZeros().scale() > 2) {
                System.out.println(avisoPrecisaoInvalida);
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

    public static String lerLinhaOuEncerrar(
            Scanner scanner,
            String mensagemEOF) {

        if (!scanner.hasNextLine()) {
            throw new NoSuchElementException(mensagemEOF);
        }

        return scanner.nextLine();
    }

    public static int lerOpcaoNumerica(
            Scanner scanner,
            int minimo,
            int maximo,
            String textoPergunta,
            String avisoOpcaoInvalida,
            String avisoEntradaInvalida,
            String mensagemEOF) {

        int num = 0;

        while (num < minimo || num > maximo) {
            try {
                System.out.print(textoPergunta);
                num = scanner.nextInt();

                lerLinhaOuEncerrar(scanner, mensagemEOF);

                System.out.println();

                if (num < minimo || num > maximo) {
                    System.out.println(avisoOpcaoInvalida);
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println(avisoEntradaInvalida);
                System.out.println();

                lerLinhaOuEncerrar(scanner, mensagemEOF);
            }
        }

        return num;
    }

    public static String lerDescricao(
            Scanner scanner,
            String textoPergunta,
            String avisoOpcaoInvalida,
            String avisoTextoPergunta,
            String mensagemEOF) {

        System.out.print(textoPergunta);

        String desc = lerLinhaOuEncerrar(scanner, mensagemEOF).strip();

        while (desc.isEmpty()) {
            System.out.println(avisoOpcaoInvalida);
            System.out.print(avisoTextoPergunta);

            desc = lerLinhaOuEncerrar(scanner, mensagemEOF).strip();
        }

        return desc;
    }
}


