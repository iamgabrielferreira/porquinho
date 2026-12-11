package telas;

import modelo.Usuario;
import utilitarios.LeituraDadosUsuario;

import java.util.Scanner;

public class CadastroUsuario {

    public static Usuario cadastrarUsuario(Scanner scanner) {

        Usuario usuario = null;

        System.out.println("=== CADASTRO DE USUÁRIO ===");
        System.out.println();
        System.out.println("Seja bem-vindo(a) ao Porquinho!");
        System.out.println("Antes de começar a economizar, vamos nos conhecer.");
        System.out.println();

        while (usuario == null) {

            System.out.print("Como podemos chamar você?: ");
            String nome = LeituraDadosUsuario.lerLinhaOuEncerrar(
                    scanner,
                    "O Porquinho não recebeu mais dados de entrada. Encerrando o cadastro."
            );

            System.out.print("E para mantermos contato, qual é o seu telefone? (DDD, Parênteses e hífen são aceitos): ");
            String telefone = LeituraDadosUsuario.lerLinhaOuEncerrar(
                    scanner,
                    "O Porquinho não recebeu mais dados de entrada. Encerrando o cadastro."
            );

            System.out.print("E qual é o seu melhor email para contato?: ");
            String email = LeituraDadosUsuario.lerLinhaOuEncerrar(
                    scanner,
                    "O Porquinho não recebeu mais dados de entrada. Encerrando o cadastro."
            );

            try {
                usuario = new Usuario(nome, telefone, email);
                System.out.println();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Vamos tentar de novo.");
                System.out.println();
            }
        }

        System.out.println("Oba, " + usuario.getNome() + "! Agora você faz parte do Porquinho. Cadastro realizado com sucesso!");
        System.out.println();

        return usuario;
    }
}

