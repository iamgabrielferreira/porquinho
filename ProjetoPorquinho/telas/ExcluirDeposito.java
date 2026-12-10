package telas;

import modelo.Deposito;
import modelo.Porquinho;
import utilitarios.FormatadorData;
import utilitarios.FormatadorMoeda;
import utilitarios.LeituraDadosUsuario;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExcluirDeposito {
    public static void excluirDeposito(Porquinho porquinho, Scanner scanner) {

        System.out.println("=== EXCLUIR DEPÓSITO ===");
        System.out.println();

        if (porquinho.getDepositos().isEmpty()) {
            System.out.println("Não há depósitos cadastrados para excluir. \nSeu Porquinho não encontrou nada para remover.");
            System.out.println();
            return;

        }

        ExibirDeposito.exibirDeposito(porquinho);

        if (!confirmacaoExclusao(scanner)) {
            return;
        }

        int numero = 0;

        while (numero <= 0 || numero > porquinho.getDepositos().size()) {
            try {
                System.out.print("Qual Depósito o Porquinho deve remover? Digite o número: ");
                numero = scanner.nextInt();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
                System.out.println();

                if (numero <= 0 || numero > porquinho.getDepositos().size()) {
                    System.out.println("Número inválido. Escolha um deposito seguindo a tabela disponível.");
                    System.out.println();
                }

            } catch (InputMismatchException e) {
                System.out.println("O Porquinho precisa de um número para encontrar o depósito.");
                System.out.println();
                LeituraDadosUsuario.lerLinhaOuEncerrar(scanner);
            }
        }

        numero -= 1;

        Deposito depositoExcluido = porquinho.excluirDeposito(numero);

        System.out.println("DEPÓSITO EXCLUÍDO COM SUCESSO!");
        System.out.println("DESCRIÇÃO: " + depositoExcluido.getDescricao());
        System.out.printf("VALOR: %s%n", FormatadorMoeda.formatar(depositoExcluido.getValor()));
        System.out.println("CATEGORIA: " + depositoExcluido.getCategoria().getNome());
        System.out.println("DATA: " + FormatadorData.formatar(depositoExcluido.getData()));
        System.out.println("Esse depósito não faz mais parte do seu Porquinho.");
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