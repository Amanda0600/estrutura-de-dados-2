package modelos;

/** Enum com os servicos da clinica, cada um com duracao (min) e preco. */
public enum TipoServico {
    LIMPEZA_DE_PELE("Limpeza de pele", 60, 120.00),
    MASSAGEM("Massagem relaxante", 50, 150.00),
    DEPILACAO("Depilacao", 30, 80.00),
    MANICURE("Manicure", 40, 45.00),
    DRENAGEM_LINFATICA("Drenagem linfatica", 60, 130.00);

    private final String descricao;
    private final int duracaoMinutos;
    private final double preco;

    TipoServico(String descricao, int duracaoMinutos, double preco) {
        this.descricao = descricao;
        this.duracaoMinutos = duracaoMinutos;
        this.preco = preco;
    }

    public String getDescricao() { return descricao; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
    public double getPreco() { return preco; }
}
