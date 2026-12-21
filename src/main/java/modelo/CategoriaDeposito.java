package modelo;

public enum CategoriaDeposito {
    SALARIO("Salário"),
    PRESENTE("Presente"),
    TRANSFERENCIA("Transferência"),
    VENDA("Venda"),
    OUTROS("Outros");

    private final String nome;

    CategoriaDeposito(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
