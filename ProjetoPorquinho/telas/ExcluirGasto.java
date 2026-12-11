package telas;

import modelo.GastoPorquinho;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.util.Scanner;

public class ExcluirGasto {

    public static void excluirGasto(Porquinho porquinho, Scanner scanner) {

        System.out.println("=== EXCLUIR GASTOS ===");
        System.out.println();

        if (porquinho.getGastos().isEmpty()) {
            System.out.println("Não há gastos cadastrados para excluir. \nSeu Porquinho não encontrou nada para remover.");
            System.out.println();
            return;
        }

        ExibirGasto.exibirGasto(porquinho);

        if (!confirmacaoExclusao(scanner)) {
            return;
        }

        int numero = LeituraDadosUsuario.lerOpcaoNumerica(
                scanner,
                1,
                porquinho.getGastos().size(),
                "Qual gasto o Porquinho deve remover? Digite o número: ",
                "Número inválido. Escolha um gasto seguindo a tabela disponível.",
                "O Porquinho precisa de um número para encontrar o gasto.",
                "O Porquinho não recebeu mais dados de entrada. Encerrando a operação."
        );

        numero -= 1;

        GastoPorquinho gastoExcluido = porquinho.excluirGasto(numero);

        System.out.println("GASTO EXCLUÍDO COM SUCESSO!");
        System.out.println("DESCRIÇÃO: " + gastoExcluido.getDescricao());
        System.out.printf("VALOR: %s%n", FormatadorMoeda.formatar(gastoExcluido.getValor()));
        System.out.println("CATEGORIA: " + gastoExcluido.getCategoria().getNome());
        System.out.println("DATA: " + FormatadorData.formatar(gastoExcluido.getData()));
        System.out.println("Esse gasto não faz mais parte do seu Porquinho.");
        System.out.println();
    }

    private static boolean confirmacaoExclusao(Scanner scanner) {

        System.out.print("Opa! Deseja mesmo acessar a opção de exclusão? (S/N): ");

        String confirmacao = LeituraDadosUsuario.lerLinhaOuEncerrar(
                scanner,
                "O Porquinho não recebeu mais dados de entrada. Encerrando a operação."
        );

        System.out.println();

        while (!confirmacao.equalsIgnoreCase("N") && !confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Informe apenas com (S) ou (N).");
            System.out.print("Deseja acessar a opção de exclusão?: ");

            confirmacao = LeituraDadosUsuario.lerLinhaOuEncerrar(
                    scanner,
                    "O Porquinho não recebeu mais dados de entrada. Encerrando a operação."
            );

            System.out.println();
        }

        if (confirmacao.equalsIgnoreCase("N")) {
            System.out.println("Retornando para o menu...");
            System.out.println();
            return false;
        }

        return true;
    }
}
