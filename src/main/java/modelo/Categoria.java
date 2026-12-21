package modelo;

public enum Categoria {
    MORADIA("Moradia"),
    ALIMENTACAO("Alimentação"),
    TRANSPORTE("Transporte"),
    SAUDE("Saúde"),
    LAZER_E_ESTILO_DE_VIDA("Lazer e Estilo de Vida"),
    EDUCACAO("Educação"),
    DIVIDAS("Dívidas"),
    INVESTIMENTO("Investimento"),
    OUTROS("Outros");

    private final String nome;

    Categoria(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}

