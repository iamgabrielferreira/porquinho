package modelo;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PorquinhoTest {

    @Test
    void porquinhoNovoTemSaldoZero() {
        Porquinho porquinho = new Porquinho();

        BigDecimal saldo = porquinho.getSaldo();

        assertEquals(
                BigDecimal.ZERO,
                saldo);
    }

    @Test
    void depositoAumentaOSaldo() {
        Porquinho porquinho = new Porquinho();

        Deposito deposito = new Deposito(new BigDecimal("100"), CategoriaDeposito.OUTROS);

         porquinho.alimentarPorquinho(deposito);
        BigDecimal saldoAtual = porquinho.getSaldo();

        assertEquals(
                new BigDecimal("100"),
                saldoAtual);
    }
}
