package telas;

import modelo.Porquinho;
import modelo.Usuario;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Menu {

    private static final int ALIMENTAR_PORQUINHO = 1;
    private static final int CADASTRAR_GASTO = 2;
    private static final int LISTAR_GASTOS = 3;
    private static final int RESUMO_FINANCEIRO = 4;
    private static final int EXCLUIR_GASTO = 5;
    private static final int EXCLUIR_DEPOSITO = 6;
    private static final int COFRE_VALORES = 7;
    private static final int EXTRATO = 8;
    private static final int SAIR = 9;
    private static final int ERRO_LEITURA = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            Usuario usuario = CadastroUsuario.cadastrarUsuario(scanner);

            exibirBoasVindas(usuario);

            int opcao = 0;
            while (opcao != SAIR) {
                exibirMenu();

                opcao = lerOpcao(scanner);

                executarOpcao(opcao, usuario, scanner);
            }

        } catch (NoSuchElementException e) {
            System.out.println("\\nEntrada encerrada. Até a próxima!");
            System.out.println();
        }
        finally {
            scanner.close();
        }
    }

    private static void exibirBoasVindas(Usuario usuario) {
        System.out.println("================================");
        System.out.println(" BEM-VINDO, " + usuario.getNome());
        System.out.println("================================");
        System.out.println();
    }

    private static void exibirMenu() {
        System.out.println("=== MENU PORQUINHO ===");
        System.out.println("1- Alimentar Porquinho");
        System.out.println("2- Cadastrar Gasto");
        System.out.println("3- Listar Gastos");
        System.out.println("4- Consultar Resumo Financeiro");
        System.out.println("5- Excluir Gasto");
        System.out.println("6- Excluir Deposito");
        System.out.println("7- Cofre de Valores");
        System.out.println("8- Extrato");
        System.out.println("9- Sair do programa");
    }

    private static int lerOpcao(Scanner scanner) {
        try {
            System.out.print("Digite a opção de sua preferência: ");
            int opcao = scanner.nextInt();
            System.out.println();

            scanner.nextLine();

            return opcao;

        } catch (InputMismatchException e) {
            System.out.println("ATENÇÃO: O porquinho aceita apenas números.");
            System.out.println("Digite apenas números inteiros no menu.");
            scanner.nextLine();
            System.out.println();

            return ERRO_LEITURA;

        } catch (NoSuchElementException e) {
            return SAIR;
        }
    }

    private static void executarOpcao(
            int opcao,
            Usuario usuario,
            Scanner scanner) {

        Porquinho porquinho = usuario.getPorquinho();

        switch (opcao) {

            case ALIMENTAR_PORQUINHO ->
                    AlimentarPorquinho.alimentarPorquinho(porquinho, scanner);

            case CADASTRAR_GASTO ->
                    CadastroGastos.cadastrarGasto(porquinho, scanner);

            case LISTAR_GASTOS ->
                    ListarGasto.listarGasto(porquinho);

            case RESUMO_FINANCEIRO ->
                    ResumoFinanceiro.resumoFinanceiro(porquinho);

            case EXCLUIR_GASTO ->
                    ExcluirGasto.excluirGasto(porquinho, scanner);

            case EXCLUIR_DEPOSITO ->
                    ExcluirDeposito.excluirDeposito(porquinho, scanner);

            case COFRE_VALORES ->
                    CofreDeValores.cofrinho(porquinho);

            case EXTRATO ->
                Extrato.exibir(porquinho);

            case SAIR -> {
                System.out.println("Fechando o modelo.Porquinho...");
                System.out.println("Até a próxima!");
            }

            case ERRO_LEITURA -> {
                System.out.println("Opção inválida. Escolha uma opção disponível no menu.");
                System.out.println();
            }

            default ->
                    System.out.println("Opção inválida/inexistente. Tente novamente.");
        }
    }
}