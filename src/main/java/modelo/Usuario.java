package modelo;

import java.time.LocalDateTime;

public class Usuario {
    private static int proximoId = 1; // provisório
    private final int id; // atributo
    private String nome, telefone, email;
    private static final String COD_PAIS = "+55";
    private final LocalDateTime dataAcesso;
    private final Porquinho porquinho;


    public Usuario(String nome, String telefone, String email) {
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
        this.id = proximoId++;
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

    private void setNome(String n) {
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


    private void setTelefone(String tel) {
        if (tel == null || tel.isBlank()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem telefone."
            );
        }

        tel = tel.strip();

        if (!tel.matches("^\\+?[0-9() -]+$")) {
            throw new IllegalArgumentException(
                    "Formato de telefone inválido."
            );
        }

        tel = tel.replaceAll("[^0-9]", "");

        if (tel.startsWith("55") && (tel.length() == 12 || tel.length() == 13)) {
            tel = tel.substring(2);
        }

        if (tel.length() != 10 && tel.length() != 11) {
            throw new IllegalArgumentException(
                    "Telefone deve conter DDD e número válido."
            );
        }

        int ddd = Integer.parseInt(tel.substring(0, 2));

        if (ddd < 11 || ddd > 99) {
            throw new IllegalArgumentException(
                    "DDD inválido."
            );
        }

        if (tel.matches("(\\d)\\1+")) {
            throw new IllegalArgumentException(
                    "Telefone inválido."
            );
        }

        telefone = tel;
    }



    private void setEmail(String em) {
        if (em != null) {
            em = em.strip().toLowerCase();
        }

        if (em == null || em.isEmpty()) {
            throw new IllegalArgumentException(
                    "O Porquinho não permite Usuário sem email."
            );
        }
        else if (!em.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) { // ! -> operador lógico NOT
            throw new IllegalArgumentException(
                    "O Porquinho não permite Email sem @."
            );
        }
        else {
            email = em;
        }
    }
}