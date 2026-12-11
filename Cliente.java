package modelos;

/** Cliente da clinica. Dois clientes sao iguais se tiverem o mesmo codigo. */
public class Cliente {
    private final int codigo;
    private final String nome;
    private final String telefone;

    public Cliente(int codigo, String nome, String telefone) {
        this.codigo = codigo;
        this.nome = nome;
        this.telefone = telefone;
    }

    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        return codigo == ((Cliente) o).codigo;
    }

    @Override
    public int hashCode() { return Integer.hashCode(codigo); }

    @Override
    public String toString() {
        return "Cliente #" + codigo + " - " + nome + " (" + telefone + ")";
    }
}
