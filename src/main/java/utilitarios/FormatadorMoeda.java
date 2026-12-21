package utilitarios;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class FormatadorMoeda {
    public static final Locale LOCALIDADE_BR = Locale.of("pt", "BR");

    public static String formatar(BigDecimal valor) {
        NumberFormat formatador = NumberFormat.getCurrencyInstance(LOCALIDADE_BR);
        return formatador.format(valor);
    }
}
