import java.util.InputMismatchException;
import java.util.Scanner;

public class LeituraDadosUsuario {
    public static double lerValorPositivo(Scanner scanner,
                                          String textoPergunta,
                                          String avisoValorMenorOuIgualZero,
                                          String avisoEntradaInvalida) {

        double valor = 0;

        while (valor <= 0 || Double.isNaN(valor) || Double.isInfinite(valor)) {
            try {
                System.out.print(textoPergunta);
                valor = scanner.nextDouble();
                System.out.println();
                scanner.nextLine();

                if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                    throw new IllegalArgumentException(
                           "O Porquinho não aceita valores inválidos. Informe um valor positivo e finito."
                    );
                }
                if (valor <= 0) {
                    System.out.println(avisoValorMenorOuIgualZero);
                    System.out.println();
                }

            } catch (InputMismatchException | IllegalArgumentException e) {
                if (e instanceof InputMismatchException) {
                    System.out.println(avisoEntradaInvalida);
                    scanner.nextLine();
                }
                else if (e instanceof IllegalArgumentException) {
                    System.out.println(e.getMessage());
                    scanner.nextLine();
                }
                System.out.println();
            }
        }
        return valor;
    }
}

