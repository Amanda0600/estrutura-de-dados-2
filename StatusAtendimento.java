package modelos;

/** Enum com os estados possiveis de um atendimento (valores fixos do dominio). */
public enum StatusAtendimento {
    AGUARDANDO("Aguardando"),
    EM_ATENDIMENTO("Em atendimento"),
    CONCLUIDO("Concluido"),
    CANCELADO("Cancelado");

    private final String descricao;

    StatusAtendimento(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
