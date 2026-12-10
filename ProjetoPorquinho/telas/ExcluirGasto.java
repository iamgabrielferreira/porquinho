package telas;

import modelo.GastoPorquinho;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.util.InputMismatchException;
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

        int numero = 0;

        while (numero <= 0 || numero > porquinho.getGastos().size()) {
            try {
                System.out.print("Qual gasto o Porquinho deve remover? Digite o número: ");
                numero = scanner.nextInt();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
                System.out.println();

                if (numero <= 0 || numero > porquinho.getGastos().size()) {
                    System.out.println("Número inválido. Escolha um gasto seguindo a tabela disponível.");
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println("O Porquinho precisa de um número para encontrar o gasto.");
                System.out.println();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
            }
        }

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
        String confirmacao = LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
        System.out.println();

        while (!confirmacao.equalsIgnoreCase("N") && !confirmacao.equalsIgnoreCase("S")) {
            System.out.println("Informe apenas com (S) ou (N).");
            System.out.print("Deseja acessar a opção de exclusão?: ");
            confirmacao = LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
            System.out.println();
        }

        if (confirmacao.equalsIgnoreCase("N")) {
            System.out.println("Retornando para o menu...");
            System.out.println();
            return false;
        }
        else {
            return true;
        }
    }
}