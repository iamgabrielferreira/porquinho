import java.time.LocalDateTime;

public class Usuario {
    private static int proximoId = 1; // provisório
    private final int id; // atributo
    private String nome;
    private static final String COD_PAIS = "+55";
    private String telefone;
    private String email;
    private final LocalDateTime dataAcesso;
    private final Porquinho porquinho;


    public Usuario(String nome, String telefone, String email) {
        this.id = proximoId++;
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
        this.dataAcesso = LocalDateTime.now();
        this.porquinho = new Porquinho();
    }

    public Porquinho getPorquinho() {
        return porquinho;
    }

    public int getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return COD_PAIS + telefone;
    }

    public LocalDateTime getDataAcesso() {
        return dataAcesso;
    }

    public void setNome(String n) {
        if (n != null) {
            n = n.strip();
        }
        if (n == null || n.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem nome."
            );
        }
        else {
            nome = n;
        }
    }

    public void setTelefone(String tel) {
        if (tel != null) {
            tel = tel.strip();
        }

        if (tel == null || tel.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem telefone."
            );
        }

        tel = tel.replaceAll("[^0-9]", "");

        if (tel.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite telefone sem números."  // remove tudo que não é dígito
            );
        }

        if (tel.length() < 10 || tel.length() > 11) {
            throw new IllegalArgumentException(
                    "Telefone deve conter entre 10 e 11 dígitos."
            );
        }
        else {
            telefone = tel;
        }
    }


    public void setEmail(String em) {
        if (em != null) {
            em = em.strip().toLowerCase();
        }

        if (em == null || em.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem email."
            );
        }
        else if (!em.matches("^[^@.]+@[^@.]+\\.com$")) { // ! -> operador lógico NOT | contains() -> verifica se existe determinado conteúdo na String
            throw new IllegalArgumentException(
                    "O Porquinho não permite Email sem @."
            );
        }
        else {
            email = em;
        }
    }
}

/*
 * REGEX PARA VALIDAÇÃO DE EMAIL:
 *
 * "^[^@.]+@[^@.]+\\.com$"
 *
 * ^       -> Indica o início da String.
 * [^@.]+  -> Exige um ou mais caracteres diferentes de @ e .
 * @       -> Exige a presença do símbolo @.
 * [^@.]+  -> Exige um ou mais caracteres diferentes de @ e .
 * \\.     -> Exige um ponto literal (.) na String.
 * com     -> Exige o texto "com".
 * $       -> Indica o final da String.
 */