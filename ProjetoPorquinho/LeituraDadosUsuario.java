import java.math.BigDecimal;
import java.util.Scanner;

public class LeituraDadosUsuario {
    public static BigDecimal lerValorPositivo(Scanner scanner,
                                          String textoPergunta,
                                          String avisoValorMenorOuIgualZero,
                                          String avisoEntradaInvalida) {

        BigDecimal valor = BigDecimal.ZERO;

        while (valor.compareTo(BigDecimal.ZERO) <= 0) {
            try {
                System.out.print(textoPergunta);
                valor = new BigDecimal(scanner.nextLine().trim().replace(",","."));
                System.out.println();

                if (valor.scale() > 2) {
                    System.out.println("Digite um valor com no máximo duas casas decimais.");
                    System.out.println();
                    continue;
                }

                System.out.println();

                if (valor.compareTo(BigDecimal.ZERO) <= 0) {
                    System.out.println(avisoValorMenorOuIgualZero);
                    System.out.println();
                }

            } catch (IllegalArgumentException e) {
                System.out.println(avisoEntradaInvalida);
                System.out.println();
            }
        }
        return valor;
    }
}


