package modelos;

/** Um atendimento: liga um cliente a um servico, com status e horario de chegada. */
public class Atendimento {
    private final int codigo;
    private final Cliente cliente;
    private final TipoServico servico;
    private StatusAtendimento status;
    private final int horarioChegada; // minutos desde 00:00

    public Atendimento(int codigo, Cliente cliente, TipoServico servico, int horarioChegada) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.servico = servico;
        this.horarioChegada = horarioChegada;
        this.status = StatusAtendimento.AGUARDANDO;
    }

    public int getCodigo() { return codigo; }
    public Cliente getCliente() { return cliente; }
    public TipoServico getServico() { return servico; }
    public StatusAtendimento getStatus() { return status; }
    public void setStatus(StatusAtendimento status) { this.status = status; }
    public int getHorarioChegada() { return horarioChegada; }
    public double getValor() { return servico.getPreco(); }

    /** Converte os minutos em texto HH:mm. */
    public String getHorarioFormatado() {
        return String.format("%02d:%02d", horarioChegada / 60, horarioChegada % 60);
    }

    @Override
    public String toString() {
        return String.format("Atend. #%d | %s | %s | %s | %s | R$ %.2f",
                codigo, getHorarioFormatado(), cliente.getNome(),
                servico.getDescricao(), status.getDescricao(), getValor());
    }
}
