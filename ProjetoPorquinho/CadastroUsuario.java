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
            String nome = scanner.nextLine();

            System.out.print("E para mantermos contato, qual é o seu telefone? (DDD, Parênteses e hífen são aceitos): ");
            String telefone = scanner.nextLine();

            System.out.print("E qual é o seu melhor email para contato?: ");
            String email = scanner.nextLine();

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

// TODO: Implementar validações individuais para cada entrada (nome, telefone e email),
// permitindo corrigir apenas o campo inválido sem reiniciar todo o cadastro.