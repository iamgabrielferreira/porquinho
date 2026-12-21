package telas;

import modelo.Categoria;
import modelo.Porquinho;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.math.BigDecimal;
import java.util.Scanner;

public class CadastroGastos {

    public static void cadastrarGasto(Porquinho porquinho, Scanner scanner) {

        Categoria[] todasCategorias = Categoria.values();

        System.out.println("=== CADASTRO DE GASTOS ===");
        System.out.println();

        String descricao = LeituraDadosUsuario.lerDescricao(
                scanner,
                "O que fez seu Porquinho gastar hoje? (Ex: Mercado, Roupas): ",
                "Seu Porquinho precisa saber onde o dinheiro foi gasto.",
                "Informe novamente a descrição do gasto: ",
                "Não há mais dados de entrada disponíveis."
        );

        BigDecimal valor = LeituraDadosUsuario.lerValorPositivo(
                scanner,
                "Quanto o Porquinho desembolsou? R$",
                "O Porquinho não registra gastos de R$ 0,00 ou valores negativos.",
                "Informe um valor.",
                "O Porquinho só entende números. Digite um valor válido.",
                "Digite um valor com no máximo duas casas decimais.",
                "Não há mais dados de entrada disponíveis."
        );

        System.out.println("== CATEGORIAS DE GASTOS ==");

        for (int i = 0; i < todasCategorias.length; i++) {
            System.out.println((i + 1) + "- " + todasCategorias[i].getNome());
        }

        int num = LeituraDadosUsuario.lerOpcaoNumerica(
                scanner,
                1,
                todasCategorias.length,
                "Digite uma opção: ",
                "Opção inválida. Escolha um número dentro do intervalo permitido.",
                "O Porquinho precisa de um número para escolher a categoria.",
                "Não há mais dados de entrada disponíveis."
        );

        Categoria categoria = todasCategorias[num - 1];

        porquinho.cadastrarGasto(descricao, valor, categoria);

        System.out.println();
        System.out.println("GASTO CADASTRADO COM SUCESSO!");
        System.out.println("DESCRIÇÃO: " + descricao);
        System.out.printf("VALOR GASTO: %s%n", FormatadorMoeda.formatar(valor));
        System.out.println("CATEGORIA: " + categoria.getNome());
        System.out.println("Seu Porquinho já está de olho nesse gasto!");
        System.out.println();
    }
}


